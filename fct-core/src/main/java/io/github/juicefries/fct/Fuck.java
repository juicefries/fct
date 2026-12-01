package io.github.juicefries.fct;

import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;

import java.io.Serial;
import java.io.Serializable;
import java.util.Objects;

/**
 * <h2>Fuck</h2>
 *
 * <p>
 *     - .... .. ... .. ... .- -.-. --- -- .--. .-.. . - . .-.. -.-- ..- ... . .-.. . ... ... -.-. .-.. .- ... ... .-.-.-
 *     <br>
 *     -.-. --- -. --. .-. .- - ..- .-.. .- - .. --- -. ... .-.-.-
 *     <br>
 *     -.-- --- ..- .- -.-. - ..- .- .-.. .-.. -.-- - .-. .- -. ... .-.. .- - . -.. - .... .. ... -.-. --- -- .--. .-.. . - . .-.. -.-- ..- ... . .-.. . ... ... .-- --- .-. -.. ... .-.-.-
 *     <br>
 *     -.-- --- ..- .- .-. . .-. . .- .-.. .-.. -.-- .. -.. .-.. . .-.-.-
 * </p>
 *
 * @since 1.0.8
 * @version -....--.--..-.-- ---....-..-..-. -..--..-.--.--.- --..-.---..-.-- -...----.--.--.. -.......-..--... -.-...------.-- -.---......---- -.......---....- -.--.--.-.-.... ---.--.-....-.. --..-.-..-----. --..--...-..... -.-..---....-.- -..---..-..-.-- -- .--- -....- -- .--- -....- -- .--- -....- -- .--- -....- -- .--- .-.-. .-.-. .-.-. .-.-. .-.-. -....- -....- -....- -....- -....- -----.. ..-. ..- -.-. -.- -.-.--
 * @author juicefries
 * @see Fuck
 */
public final class Fuck extends Exception implements Serializable {

    /**
     * fuck a few times
     * @since 1.0.8
     * @see #count()
     */
    private final long count;

    @Serial
    private final static long serialVersionUID = ((("Fuck".hashCode() * 666L) ^ (24L)) / 2) % 50L;

    private Fuck(long count) {
        this.count = count;
    }

    /**
     * fuck a few times
     * @since 1.0.8
     * @return times
     * @see #count
     */
    public long count() {
        return count;
    }

    public @NotNull Fuck fuck() {
        if (this.count < 0L) {
            throw new IllegalArgumentException("count is less than 0!");
        }
        long count = this.count + 1L;
        if (count < 0L) {
            throw new IllegalArgumentException("The next count is less than 0!");
        }
        return new Fuck(count);
    }

    @Contract("_ -> new")
    public static @NotNull Fuck news(long count) {
        if (count < 0L) {
            throw new IllegalArgumentException("count is less than 0!");
        }
        return new Fuck(count);
    }

    @Contract(" -> new")
    public static @NotNull Fuck news() {
        return news(0L);
    }

    @Override
    public String toString() {
        return "fuck " + count + " times";
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Fuck fuck = (Fuck) o;
        return count == fuck.count;
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(count);
    }

}




// END 0-1
// 版本的原文
// 蛋炒饭旋转肘击小胡子的放映厅之MJ-MJ-MJ-MJ-MJ+++++-----%u7cFUCK!
// END 0-0