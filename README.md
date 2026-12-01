# Fan Concept Toolkit

# Introduction

A GUI demo referenced from Swing.

Specific libraries can be searched in the central repository.

Starting from version 1.2.1, the platform module has been removed and deprecated.

From `1.2.1`, I basically won't be maintaining much content anymore. 

Moreover, I'm really too lazy to maintain this thing. 

I need to get ready to work on my other repository `JBGE.

Warehouse address:<https://github.com/juicefries/jbge>

# Unsubmitted version:

`fct-core` : `1.0.4` & `1.0.4.*`

`fct-platform` : `1.0.2`

# Module

`fct`-`1.0.8`

`fct-util`-`1.0.7`

`fct-lwjgl`-`1.0.6`

#Fuck

The stupid AI already said not to access outside the workspace, but it still damn accessed it.  
Damn it, messing things up.  
fct-core is a library that shouldn’t exist.

Fuck! fuck! fuck!

```xml
<dependency>
    <groupId>io.github.juicefries</groupId>
    <artifactId>fct-{module}</artifactId>
    <version>{version}</version>     
    <scope>provided</scope>
</dependency>
```
```groovy
// Groovy DSL
dependencies {
    implementation 'io.github.juicefries:fct-{module}:version'
}
```

```kotlin
// Kotlin DSL
dependencies {
    implementation("io.github.juicefries:fct-{module}:{version}")
}
```

data - 2026/12/1