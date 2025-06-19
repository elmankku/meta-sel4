# Copyright (C) 2024 Markku Ahvenjärvi <mankku@gmail.com>

SUMMARY = "Collection of small virtual devices"
HOMEPAGE = "https://github.com/elmankku/greens"
LICENSE = "MIT"
LIC_FILES_CHKSUM = "file://LICENSE;md5=9c19ca55a83d7cb7dbd79f87175b0126"

DEPENDS += "kernel-module-sel4-virt"
# bindings are generated with bindgen which depends on clang
DEPENDS += "clang-native"

SKIP_RECIPE[greens] ?= "${@bb.utils.contains('BBFILE_COLLECTIONS', 'clang-layer', '', 'Depends on clang-native from meta-clang which is not included', d)}"

SRC_URI = "git://git@github.com/elmankku/greens;protocol=ssh;branch=main"
SRC_URI += "file://0001-cargo-downgrade-lock-file-version.patch"
SRCREV = "${AUTOREV}"
S = "${WORKDIR}/git"

SRC_URI += "git://github.com/rust-vmm/vm-virtio.git;protocol=https;nobranch=1;name=vm-virtio;destsuffix=vm-virtio"
SRCREV_FORMAT .= "_vm-virtio"
SRCREV_vm-virtio = "ef53fb803aca6b4c1dcabf183748375d3f29ded4"

export SEL4_VIRT_HEADERS_PATH = "${STAGING_INCDIR}"

inherit cargo
inherit cargo-update-recipe-crates

include greens-crates.inc

do_configure[postfuncs] += "fixup_manifest_paths"
fixup_manifest_paths() {
    bbwarn "patching ${CARGO_HOME}/config"

    sed -i.bak "/^vm-virtio =/c\\
virtio-bindings = { path = \"${WORKDIR}/vm-virtio/virtio-bindings\" }\\
virtio-device = { path = \"${WORKDIR}/vm-virtio/virtio-device\" }\\
virtio-queue = { path = \"${WORKDIR}/vm-virtio/virtio-queue\" }" ${CARGO_HOME}/config
}
