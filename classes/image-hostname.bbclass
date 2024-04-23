# Copyright 2022, 2024, Technology Innovation Institute
#
# SPDX-License-Identifier: Apache-2.0

inherit vm-image

fix_hostname() {
    echo "${VM_IMAGE_HOSTNAME}" > ${IMAGE_ROOTFS}/etc/hostname
}

ROOTFS_POSTPROCESS_COMMAND += "fix_hostname; "

VM_IMAGE_HOSTNAME ?= "${VM_SYSTEM_NAME}-vm${VM_INDEX}"

export VM_IMAGE_HOSTNAME
