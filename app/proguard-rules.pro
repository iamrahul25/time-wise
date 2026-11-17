# R8 rules for release builds (see isMinifyEnabled in build.gradle.kts).
#
# Components named in AndroidManifest.xml (activities, services, receivers, widget providers)
# are kept automatically. The app saves data with SharedPreferences and org.json by hand, and uses
# no reflection or JSON libraries, so no extra keep rules are needed for its own classes.

# Readable crash reports: Play de-obfuscates with the mapping file that comes with the bundle,
# and these keep the file names and line numbers in the traces.
-keepattributes SourceFile,LineNumberTable
-renamesourcefileattribute SourceFile
