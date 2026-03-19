# Copyright (C) 2024 Markku Ahvenjärvi <mankku@gmail.com>

SUMMARY = "Collection of small virtual devices"
HOMEPAGE = "https://github.com/elmankku/greens"
LICENSE = "MIT"
LIC_FILES_CHKSUM = "file://LICENSE;md5=9c19ca55a83d7cb7dbd79f87175b0126"

DEPENDS += "kernel-module-sel4-virt"
# bindings are generated with bindgen which depends on clang
DEPENDS += "clang-native"

SRC_URI = "git://git@github.com/elmankku/greens;protocol=ssh;branch=main"
SRC_URI += "file://0001-cargo-downgrade-lock-file-version.patch"
SRCREV = "${AUTOREV}"

SRC_URI += "git://github.com/rust-vmm/vm-virtio.git;protocol=https;nobranch=1;name=vm-virtio;destsuffix=vm-virtio;type=git-dependency"
SRCREV_FORMAT .= "_vm-virtio"
SRCREV_vm-virtio = "ec17cad1c79e0525647914b33bd9238f6f509471"

export SEL4_VIRT_HEADERS_PATH = "${STAGING_INCDIR}"

inherit cargo
inherit cargo-update-recipe-crates

include greens-crates.inc

do_configure[postfuncs] += "fix_vm_virtio_patch"
fix_vm_virtio_patch() {
	# Remove the incorrect auto-generated patch
	sed -i '/\[patch\."https:\/\/github\.com\/rust-vmm\/vm-virtio\.git"\]/,/^$/d' ${CARGO_HOME}/config.toml

	cat <<- EOF >> ${CARGO_HOME}/config.toml
	[patch."https://github.com/rust-vmm/vm-virtio"]
	virtio-bindings = { path = "${UNPACKDIR}/vm-virtio/virtio-bindings" }
	virtio-device = { path = "${UNPACKDIR}/vm-virtio/virtio-device" }
	virtio-queue = { path = "${UNPACKDIR}/vm-virtio/virtio-queue" }
	EOF
}
