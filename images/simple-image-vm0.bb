# Copyright 2022, 2024, Technology Innovation Institute
#
# SPDX-License-Identifier: Apache-2.0

require recipes-graphics/images/core-image-weston.bb
inherit image-hostname vm-image-features vm-guest-images-install

SUMMARY = "simple vm0"

IMAGE_INSTALL:append = " \
    ${@bb.utils.contains("MACHINE_FEATURES", "pci", "pciutils", "", d)} \
    ${@bb.utils.contains("MACHINE_FEATURES", "usbhost", "usbutils", "", d)} \
    "

IMAGE_FEATURES += " \
    qemu-virtualization \
    gui-benchmark \
    benchmark \
    "

export IMAGE_BASENAME = "simple-image-vm0"

export VM_IMAGE_HOSTNAME = "simple-vm0"

VM_GUEST_IMAGES ?= " \
    simple-image-vm1 \
    "
VM_GUEST_IMAGE_simple-image-vm1 = "simple-vm1.qcow2"

remove_eth0_autoconfig() {
    sed -i -e '/eth0/d' ${IMAGE_ROOTFS}${sysconfdir}/network/interfaces
}

ROOTFS_POSTPROCESS_COMMAND:append = " \
    remove_eth0_autoconfig; \
"
