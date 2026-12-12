import com.github.jengelman.gradle.plugins.shadow.tasks.ShadowJar

val versions = mapOf(
    "1_17_R1" to true,
    "1_18_R1" to true,
    "1_18_R2" to true,
    "1_19_R1" to true,
    "1_19_R2" to true,
    "1_19_R3" to true,
    "1_20_R1" to true,
    "1_20_R2" to true,
    "1_20_R3" to true,
    "1_20_R4" to true,
    "1_21_R1" to true,
    "1_21_R2" to true,
    "1_21_R3" to true,
    "1_21_R4" to true,
    "1_21_R5" to true,
    "1_21_R6" to true,
    "1_21_R7" to true,
    "26_1" to false,
    "26_2" to false,
    "26_3" to false,
    "26_4" to false,
)

dependencies {
    compileOnly("org.spigotmc:spigot-api:1.13-R0.1-SNAPSHOT") {
        version {
            strictly("1.13-R0.1-SNAPSHOT")
        }
    }

    // API

    api(project(":mobchip-base"))
    api(project(":mobchip-abstraction"))

    versions.forEach {
        api(project(":mobchip-${it.key}"))
    }
}

java {
    withJavadocJar()
}

sourceSets["main"].allJava.srcDir("src/main/javadoc")

tasks {
    compileJava {
        for (version in versions) {
            if (version.value) {
                dependsOn(project(":mobchip-${version.key}").tasks["remap"])
            }
        }
    }

    javadoc {
        enabled = true

        options {
            require(this is StandardJavadocDocletOptions)

            links("https://hub.spigotmc.org/javadocs/spigot/")
            //links("https://javadoc.io/doc/org.jetbrains/annotations-java5/23.0.0/")
        }
    }

    register("sourcesJar", Jar::class.java) {
        archiveClassifier.set("sources")

        val sources = listOf(
            sourceSets["main"].allSource,
            project(":mobchip-base").sourceSets["main"].allSource
        )

        from(sources)
    }

    jar.configure {
        artifacts {
            add("archives", getByName<Jar>("sourcesJar"))
        }
    }

    withType<ShadowJar> {
        dependsOn("sourcesJar", "javadocJar")
    }
}