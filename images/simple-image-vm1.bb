# Copyright 2022, 2024, Technology Innovation Institute
#
# SPDX-License-Identifier: Apache-2.0

require recipes-core/images/core-image-minimal.bb
inherit vm-guest-image image-hostname

IMAGE_ROOTFS_EXTRA_SPACE = "131072"

IMAGE_FEATURES += " \
    benchmark \
    gui-benchmark \
    "

add_qemu_share() {
    mkdir -p ${IMAGE_ROOTFS}/mnt/shared
    cat >> ${IMAGE_ROOTFS}${sysconfdir}/fstab <<EOF

# Mount qemu shared folder
shared /mnt/shared    9p      trans=virtio,version=9p2000.L   0 0

EOF
}

# ROOTFS_POSTPROCESS_COMMAND:append = " \
# 	add_qemu_share; \
# 	"

QB_GRAPHICS = "-device virtio-gpu-gl-pci"
