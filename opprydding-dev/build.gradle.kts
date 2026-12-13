plugins {
    id("no.nav.sykepenger.gradle-plugins.deployable")
}

sykepengerDeployable {
    mainClass = "no.nav.helse.sykepenger.vilkarsproving.opprydding_dev.AppKt"
}

dependencies {
    implementation(libs.hikaricp)
    implementation(libs.kotliquery)
    implementation(libs.postgresql)
    implementation(libs.cloud.sql.postgres.socket.factory)
    implementation(libs.rapids.and.rivers)
    implementation(libs.sp.libs.logging)

    testImplementation(project(":migreringer"))
    testImplementation(libs.rapids.and.rivers.test)
    testImplementation(libs.testcontainers.postgres)
    testImplementation(libs.flyway.database.postgresql)
}

tasks {
    test {
        failOnNoDiscoveredTests = false
    }
}
