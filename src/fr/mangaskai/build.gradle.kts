
import io.github.keiyoushi.gradle.api.ContentWarning

plugins {
    alias(kei.plugins.extension)
}

keiyoushi {
    name = "MangaSkai"
    versionCode = 1
    contentWarning = ContentWarning.MIXED

    source {
        name = "MangaSkai"
        lang = "fr"
        baseUrl = "https://mangaskai.com"
    }
}

