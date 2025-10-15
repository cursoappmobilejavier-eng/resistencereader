// Top-level build file where you can add configuration options common to all sub-projects/modules.
plugins {
    // El 'apply false' significa que estos plugins no se aplican al proyecto raíz,
    // sino que quedan disponibles para que los submódulos (como :app) los usen.
    alias(libs.plugins.android.application) apply false
    alias(libs.plugins.kotlin.android) apply false
}
