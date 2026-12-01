/*
 * The MIT License (MIT)
 *
 * Copyright (c) 2026 juicefries
 *
 * Permission is hereby granted, free of charge, to any person obtaining a copy
 * of this software and associated documentation files (the "Software"), to deal
 * in the Software without restriction, including without limitation the rights
 * to use, copy, modify, merge, publish, distribute, sublicense, and/or sell
 * copies of the Software, and to permit persons to whom the Software is
 * furnished to do so, subject to the following conditions:
 *
 * The above copyright notice and this permission notice shall be included in
 * all copies or substantial portions of the Software.
 *
 * THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND, EXPRESS OR
 * IMPLIED, INCLUDING BUT NOT LIMITED TO THE WARRANTIES OF MERCHANTABILITY,
 * FITNESS FOR A PARTICULAR PURPOSE AND NONINFRINGEMENT. IN NO EVENT SHALL THE
 * AUTHORS OR COPYRIGHT HOLDERS BE LIABLE FOR ANY CLAIM, DAMAGES OR OTHER
 * LIABILITY, WHETHER IN AN ACTION OF CONTRACT, TORT OR OTHERWISE, ARISING FROM,
 * OUT OF OR IN CONNECTION WITH THE SOFTWARE OR THE USE OR OTHER DEALINGS IN
 * THE SOFTWARE.
 *
 */

//
// Created by juicefries
// The project name is fct
// Data 2026/08/22 22:45
//

package io.github.juicefries.fct.sign;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * <h2>Groups the annotation types that mark the API surface of the FCT library.</h2>
 * <p>
 * This class is a namespace only: it declares no instance state and exists solely to host the nested annotation
 * types below, so a marker can always be referenced as {@code ApiSign.Xxx}.
 * <br> Every nested annotation is a documentation-level marker. None of them has runtime behavior, and none of them
 * is enforced by the compiler; their value lies in what Javadoc, IDE hints and source readers can see.
 * <br> All of them use {@link RetentionPolicy#CLASS}: the markers survive into the class file, so bytecode tools and
 * static analysis can read them, while reflection at runtime cannot.
 * <br> Every marker that records an introduction point exposes a {@code since()} element holding the library version
 * that introduced the annotated element, for example {@code "1.0.7"}. An empty string means the version is unknown.
 * <br> The available markers are:
 * <br> {@link SignInterface} - the annotated interface is a marker interface;
 * <br> {@link Dangerous} - the annotated API is dangerous and should be avoided;
 * <br> {@link NotRecommended} - the annotated API is discouraged but still supported;
 * <br> {@link InternalApi} - the annotated API is internal and outside the compatibility promise;
 * <br> {@link AIGenerated} - the annotated code was produced with AI assistance;
 * <br> {@link ReadOnly} - the annotated type, method result or field is read-only.
 * </p>
 *
 * @since 0.0.3
 * @author juicefries
 */
public final class ApiSign implements Uninitialized {

    /**
     * <h2>Marks the annotated interface as a marker interface.</h2>
     * <p>
     * A marker interface declares no methods and carries no behavior. It exists only as a type tag: callers test it
     * with {@code instanceof}, and the library uses its presence to enable a capability for the implementing type.
     * <br> The annotation records the intent. It does not add or remove methods, it does not make the interface empty
     * at compile time, and it does not verify that the interface really has no abstract methods.
     * <br> Apply it to interfaces only. A class is never a marker interface, and an annotation type is described by
     * {@link Retention} and {@link Target}, not by this marker.
     * </p>
     */
    @Documented
    @Retention(RetentionPolicy.CLASS)
    @Target(ElementType.TYPE)
    public @interface SignInterface {

        /**
         * The library version that introduced the annotated element, for example {@code "1.0.7"}, or an empty
         * string when the version is not recorded.
         *
         * @return the introduction version, or {@code ""} when unknown
         */
        String since() default "";
    }

    /**
     * <h2>Marks an API as dangerous: usable, but likely to cause harm.</h2>
     * <p>
     * Use it on a type, method, constructor, field, package or another annotation when the API can corrupt data,
     * break invariants, deadlock, leak resources, or otherwise fail in a way that is hard to recover from.
     * <br> This marker is stronger than {@link NotRecommended}. A discouraged API merely has a better alternative;
     * a dangerous one can damage the caller even when it is used exactly as documented.
     * <br> The marker changes nothing at compile time or runtime. It is a warning delivered through Javadoc and IDE
     * hints only, so it must be accompanied by a description of the risk in the Javadoc of the annotated element.
     * <br> When the API is also scheduled for removal, set {@link #forRemoval()} to {@code true}.
     * </p>
     */
    @Documented
    @Retention(RetentionPolicy.CLASS)
    @Target({
            ElementType.TYPE, ElementType.ANNOTATION_TYPE, ElementType.METHOD, ElementType.CONSTRUCTOR, ElementType.FIELD, ElementType.PACKAGE
    })
    public @interface Dangerous {

        /**
         * The library version that introduced the annotated element, for example {@code "1.0.7"}, or an empty
         * string when the version is not recorded.
         *
         * @return the introduction version, or {@code ""} when unknown
         */
        String since() default "";

        /**
         * <h4>Indicates whether the annotated element is scheduled for removal.</h4>
         * <p>
         * {@code true}: the element will be removed in a future release, so new code must not use it and existing
         * code should migrate away now.
         * <br> {@code false}: the element is still part of the library, even though it is dangerous.
         * <br> Defaults to {@code false}.
         * </p>
         *
         * @return {@code true} if the element is scheduled for removal
         */
        boolean forRemoval() default false;

    }

    /**
     * <h2>Marks an API as discouraged, with a better alternative available.</h2>
     * <p>
     * Use it when the API still works and is still supported, but new code should prefer something else: a
     * replacement with a clearer contract, a faster implementation, or a type that is easier to maintain.
     * <br> Unlike {@link Dangerous}, a discouraged API is not expected to harm the caller. The reason to avoid it is
     * design, not risk.
     * <br> The marker changes nothing at compile time or runtime. It is a warning delivered through Javadoc and IDE
     * hints only, so the Javadoc of the annotated element should name the recommended replacement.
     * <br> When the API is also scheduled for removal, set {@link #forRemoval()} to {@code true}.
     * </p>
     */
    @Documented
    @Retention(RetentionPolicy.CLASS)
    @Target({
            ElementType.TYPE,
            ElementType.ANNOTATION_TYPE,
            ElementType.METHOD,
            ElementType.CONSTRUCTOR,
            ElementType.FIELD,
            ElementType.PACKAGE
    })
    public @interface NotRecommended {

        /**
         * The library version that introduced the annotated element, for example {@code "1.0.7"}, or an empty
         * string when the version is not recorded.
         *
         * @return the introduction version, or {@code ""} when unknown
         */
        String since() default "";

        /**
         * <h4>Indicates whether the annotated element is scheduled for removal.</h4>
         * <p>
         * {@code true}: the element will be removed in a future release, so new code must not use it and existing
         * code should migrate away now.
         * <br> {@code false}: the element is still part of the library, even though it is discouraged.
         * <br> Defaults to {@code false}.
         * </p>
         *
         * @return {@code true} if the element is scheduled for removal
         */
        boolean forRemoval() default false;

    }

    /**
     * <h2>Marks an API as internal: exposed, but outside the public contract.</h2>
     * <p>
     * Internal APIs are public only because the library needs them across packages or modules. They may be renamed,
     * moved, replaced or deleted in any release without a deprecation cycle, and they are excluded from the
     * compatibility promise of the project.
     * <br> Apply it to a type, a method or another annotation. Code outside the library must not depend on it.
     * <br> The marker changes nothing at compile time or runtime. It is a warning delivered through Javadoc and IDE
     * hints only.
     * </p>
     */
    @Documented
    @Retention(RetentionPolicy.CLASS)
    @Target({
            ElementType.TYPE,
            ElementType.ANNOTATION_TYPE,
            ElementType.METHOD,
    })
    public @interface InternalApi {

        /**
         * The library version that introduced the annotated element, for example {@code "1.0.7"}, or an empty
         * string when the version is not recorded.
         *
         * @return the introduction version, or {@code ""} when unknown
         */
        String since() default "";
    }

    /**
     * <h2>Marks code that was produced with AI assistance.</h2>
     * <p>
     * The marker records provenance, not quality. It tells reviewers and maintainers that the annotated element was
     * drafted, completed or rewritten by an AI model, so it deserves the same review as any other contribution.
     * <br> It must not be read as "verified", "owned by the project author" or "safe to copy without reading".
     * <br> Apply it to a type, method, constructor, field, package or another annotation.
     * <br> The marker changes nothing at compile time or runtime. It is a warning delivered through Javadoc and IDE
     * hints only.
     * </p>
     *
     * @since 1.0.4
     */
    @Documented
    @Retention(RetentionPolicy.CLASS)
    @Target({
            ElementType.TYPE,
            ElementType.ANNOTATION_TYPE,
            ElementType.METHOD,
            ElementType.CONSTRUCTOR,
            ElementType.FIELD,
            ElementType.PACKAGE
    })
    public @interface AIGenerated {

        /**
         * The library version that introduced the annotated element, for example {@code "1.0.7"}, or an empty
         * string when the version is not recorded.
         *
         * @return the introduction version, or {@code ""} when unknown
         */
        String since() default "";
    }

    /**
     * <h2>Marks a read-only contract on a type, a method or a field.</h2>
     * <p>
     * This is a documentation-only annotation: it has no runtime behavior and the compiler never checks it.
     * <br> Its only purpose is to state, where people and tools can see it, whether the caller may modify the value.
     * <br> On a <b>type</b>: every instance is immutable after construction. The class exposes no setter, adder,
     * remover, clearer or any other method that changes internal state, and every subclass must keep the same promise.
     * <br> On a <b>method</b>: the returned value is a read-only copy. The implementation must return a truly
     * unmodifiable object, and any attempt to modify it must throw {@link UnsupportedOperationException}.
     * <br> On a <b>field</b>: the referenced object must not be modified by anyone outside the declaring class.
     * <br> When the annotation is absent: no read-only promise is made. The value is an independent copy that the
     * caller may modify freely whenever the type itself supports modification, and such changes never flow back to
     * the original object.
     * <br> A read-only copy must be both a copy and read-only. A live view over internal state does not qualify.
     * <br> The reaction to a write attempt is configured by {@link #throwOnWrite()}; by default the attempt fails fast.
     * </p>
     * @since 1.0.7
     * @see UnsupportedOperationException
     * @author juicefries
     * @version 1.0
     */
    @Documented
    @Retention(RetentionPolicy.CLASS)
    @Target({
            ElementType.TYPE,      // 类 / 接口 / 枚举本身只读
            ElementType.METHOD,    // 方法返回的是只读副本
            ElementType.FIELD      // 字段引用的对象只读
    })
    public @interface ReadOnly {

        /**
         * The library version that introduced the annotated element, for example {@code "1.0.7"}, or an empty
         * string when the version is not recorded.
         *
         * @return the introduction version, or {@code ""} when unknown
         */
        String since() default "";

        /**
         * <h4>Controls what happens when a caller tries to modify the annotated read-only value.</h4>
         * <p>
         * {@code true}: the write attempt fails fast with {@link UnsupportedOperationException}.
         * <br> {@code false}: the write attempt is silently ignored and leaves the value unchanged.
         * <br> Defaults to {@code true}. The element applies to annotated methods and fields; on a type it has no
         * meaning, because such a type exposes no mutator at all.
         * </p>
         *
         * @return {@code true} if a write attempt must throw, {@code false} if it must be ignored
         */
        boolean throwOnWrite() default true;
    }

    private ApiSign() {

    }

    @Override
    public String toString() {
        return getClass().getSimpleName();
    }

}
