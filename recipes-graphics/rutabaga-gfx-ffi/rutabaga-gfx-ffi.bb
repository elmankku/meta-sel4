FILESEXTRAPATHS:prepend := "${THISDIR}/${PN}:"

SUMMARY = "C FFI bindings to Rutabaga VGI"
# TODO: FIX LICENSE
LICENSE = "Apache-2.0"
LIC_FILES_CHKSUM = "file://${COMMON_LICENSE_DIR}/Apache-2.0;md5=89aea4e17d99a7cacdbeed46a0096b10"

SRC_URI = "git://chromium.googlesource.com/crosvm/crosvm.git;protocol=https;branch=main"
SRCREV = "${AUTOREV}"

SRC_URI += " \
    file://0001-yocto-Write-pc-file-to-correct-location.patch \
    file://Cargo.lock \
    "

require ${BPN}-crates.inc

S = "${WORKDIR}/git"

B = "${WORKDIR}/build"
do_configure[cleandirs] = "${B}"

inherit cargo rust pkgconfig lib_package

CARGO_SRC_DIR = "rutabaga_gfx/ffi"

CARGO_FEATURES ?= "gfxstream"
CARGO_BUILD_FLAGS += "--features '${CARGO_FEATURES}'"

CARGO_LOCK_PATH = "${S}/rutabaga_gfx/ffi/Cargo.lock"

DEPENDS += " \
    gfxstream \
    "

export CARGO_TARGET_DIR="${B}/target"

export RUST_HOST_SYS

do_compile:prepend() {
    ln -sf ${WORKDIR}/Cargo.lock ${S}/rutabaga_gfx/ffi/Cargo.lock
}

do_install:append() {
    install -m755 ${D}${rustlibdir}/librutabaga_gfx_ffi.so ${D}${libdir}/librutabaga_gfx_ffi.so.0.1.3
    ln -s librutabaga_gfx_ffi.so.0.1.3 ${D}${libdir}/librutabaga_gfx_ffi.so.0.1
    ln -s librutabaga_gfx_ffi.so.0.1.3 ${D}${libdir}/librutabaga_gfx_ffi.so.0
    ln -s librutabaga_gfx_ffi.so.0.1.3 ${D}${libdir}/librutabaga_gfx_ffi.so
    rm -rf ${D}${libdir}/rustlib

    install -d "${D}${libdir}/pkgconfig"
    install -m644 "${CARGO_TARGET_DIR}/${CARGO_TARGET_SUBDIR}/rutabaga_gfx_ffi.pc" "${D}${libdir}/pkgconfig"

    install -d "${D}${includedir}/rutabaga_gfx"
    install -m644 "${S}/rutabaga_gfx/ffi/src/include/rutabaga_gfx_ffi.h" "${D}${includedir}/rutabaga_gfx"
}
