SUMMARY = "Bridged Ethernet NFS root initramfs"
DESCRIPTION = "This image provides bridged Ethernet before NFS root."

INITRAMFS_FSTYPES += "cpio.gz.u-boot"

# Some BSPs use IMAGE_FSTYPES_<machine override> which would override
# an assignment to IMAGE_FSTYPES so we need anon python
python () {
    d.setVar("IMAGE_FSTYPES", d.getVar("INITRAMFS_FSTYPES"))
}

inherit image

# avoid circular dependencies
EXTRA_IMAGEDEPENDS = ""
KERNELDEPMODDEPEND = ""

IMAGE_INSTALL += " \
    bridge-initramfs-init \
    iperf3 \
    packagegroup-core-boot \
    libgcc \
"

# Add image features for ssh
IMAGE_FEATURES = "empty-root-password allow-empty-password allow-root-login"

IMAGE_LINGUAS = ""

FEED_DEPLOYDIR_BASE_URI = ""
IMAGE_ROOTFS_EXTRA_SPACE = "0"

