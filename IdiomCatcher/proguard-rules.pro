# App-specific R8 rules.
# Leave this file narrow. Broad -keep rules pull the Play Console obfuscation,
# optimization, and shrinking scores back down. Compose, AndroidX, and Kotlin
# already ship the consumer rules this app needs.
# Do not add -dontobfuscate or -dontoptimize.
