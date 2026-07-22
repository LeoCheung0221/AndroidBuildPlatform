# Maven coordinates
platform.groupId=com.leocheung.platform
platform.convention.groupId=com.leocheung.platform.gradle

# Plugin IDs (build-logic register)
plugin.root=com.leocheung.platform.root
plugin.application=com.leocheung.platform.android.application
plugin.library=com.leocheung.platform.android.library
plugin.feature=com.leocheung.platform.android.feature
plugin.compose=com.leocheung.platform.android.compose
plugin.hilt=com.leocheung.platform.android.hilt
plugin.kotlin.library=com.leocheung.platform.kotlin.library
plugin.version.audit=com.leocheung.platform.version.audit
plugin.settings=com.leocheung.platform.settings

# Module naming (consumer apps)
module.app=app
module.feature=<domain>   # feature:home, feature:feed
module.core.common=core:common

# Version Semver
# MAJOR: AGP bump / compileSdk jump / breaking plugin API
# MINOR: new catalog entries / new convention plugin
# PATCH: library patch bumps only
