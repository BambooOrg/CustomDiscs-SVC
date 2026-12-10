val githubUser = providers.exec {
    commandLine("gh", "api", "user", "--jq", ".login")
}.standardOutput.asText.map { it.trim() }

val githubToken = providers.exec {
    commandLine("gh", "auth", "token")
}.standardOutput.asText.map { it.trim() }

@Suppress("UnstableApiUsage")
dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        mavenCentral()
        mavenLocal()
        maven("https://repo.subkek.space/maven-public") { name = "subkek" }
        maven("https://repo.papermc.io/repository/maven-public/") { name = "papermc" }
        maven("https://maven.maxhenkel.de/repository/public") { name = "maxhenkel" }
        maven("https://maven.lavalink.dev/snapshots") { name = "lavalink-snapshots" }
        maven("https://maven.lavalink.dev/releases") { name = "lavalink-releases" }
        maven("https://repo.codemc.io/repository/maven-releases/") { name = "codemc" }
        maven("https://repo.tcoded.com/releases") { name = "tcoded" }
    }
}

rootProject.name = "CustomDiscs"
include(":api")
include(":api-test")
