# SPDX-License-Identifier: Apache-2.0
SUMMARY = "QEMU for seL4 virtualization"
DESCRIPTION = "Custom QEMU build for seL4 microkernel virtualization"

require recipes-devtools/qemu/qemu.inc

DEPENDS += "glib-2.0 zlib pixman"

DEPENDS:append:libc-musl = " libucontext"

CFLAGS += "${@bb.utils.contains('DISTRO_FEATURES', 'x11', '', '-DEGL_NO_X11=1', d)}"
LDFLAGS:append:toolchain-clang:x86 = " -latomic"

RDEPENDS:${PN}-common:class-target += "bash"

EXTRA_OECONF:append:class-target = " --target-list=${@get_qemu_system_target_list(d)}"

# Add path to upstream qemu for reusing patches
FILESEXTRAPATHS:append := ":${@bb.utils.which('${BBPATH}', 'recipes-devtools/qemu/qemu')}"

SRC_URI:pn-qemu-sel4 = "gitsm://github.com/tiiuae/qemu-sel4-virtio.git;protocol=https;destsuffix=${BPN}-${PV};branch=tii/main \
    file://0001-Do-not-load-DTB-on-seL4-guest.patch \
    file://0001-Add-meson-subprojects.patch \
    file://0010-configure-lookup-meson-exutable-from-PATH.patch \
    file://0011-qemu-Ensure-pip-and-the-python-venv-aren-t-used-for-.patch \
    file://qemu-guest-agent.init \
    file://qemu-guest-agent.udev \
    "
SRCREV:pn-qemu-sel4 = "${AUTOREV}"
PATCHTOOL = "git"

# Not supported by QEMU
DISABLE_STATIC = ""

# Target architecture (ARM64 only for seL4 use case)
QEMU_TARGETS = "aarch64"

# Dependencies for seL4 kernel module (only on target, not native builds)
QEMU_SEL4_DEPS = ""
QEMU_SEL4_DEPS:class-target = "kernel-module-sel4-virt"
DEPENDS += "${QEMU_SEL4_DEPS}"

# Package configuration - enable seL4 support and vhost features
PACKAGECONFIG[sel4] = "--enable-sel4,--disable-sel4,,"
PACKAGECONFIG[vhost-user] = "--enable-vhost-user,--disable-vhost-user,,"
PACKAGECONFIG[vhost-user-blk] = "--enable-vhost-user-blk-server,--disable-vhost-user-blk-server,,"

# Default package config for target builds
PACKAGECONFIG:class-target = " \
    fdt \
    pie \
    kvm \
    sel4 \
    virtfs \
    sdl \
    vhost \
    vhost-user \
    vhost-user-blk \
    ${@bb.utils.contains('DISTRO_FEATURES', 'opengl', 'virglrenderer epoxy', '', d)} \
"

PROVIDES = "virtual/qemu-sel4"

# Conflict with standard qemu to prevent both being installed
RCONFLICTS:${PN} = "qemu"

do_install:append() {
    # These files are removed in qemu.inc but with different path
    rm ${D}${datadir}/${BPN}/s390-netboot.img -f
    rm ${D}${datadir}/${BPN}/s390-ccw.img -f
    rm ${D}${datadir}/${BPN}/hppa* -f
}
