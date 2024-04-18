FILESEXTRAPATHS:prepend := "${THISDIR}/${PN}:"

SUMMARY = "Graphics streaming kit"
LICENSE = "Apache-2.0"
LIC_FILES_CHKSUM = "file://${COMMON_LICENSE_DIR}/Apache-2.0;md5=89aea4e17d99a7cacdbeed46a0096b10"

inherit meson pkgconfig lib_package

SRC_URI = "git://android.googlesource.com/platform/hardware/google/gfxstream.git;protocol=https;branch=main \
           file://0001-Fix-Meson-build.patch \
           "
SRCREV = "${AUTOREV}"

S = "${WORKDIR}/git"

DEPENDS += " \
    aemu \
    glm \
    libdrm \
    libx11 \
    "
