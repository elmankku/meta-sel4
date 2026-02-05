FILESEXTRAPATHS:prepend := "${THISDIR}/${PN}:"

LICENSE = "CLOSED"

SUMMARY = "Bridged Ethernet setup initramfs for NFS root"

SRC_URI += " \
    file://init \
"

S = "${UNPACKDIR}"

RDEPENDS:${PN} += " \
    busybox \
    bridge-utils \
    tunctl \
    kernel-module-tun \
    openssh-sshd \
    iperf3 \
    libgcc \
"

do_install:append() {
    install -m 0755 ${S}/init ${D}
}

do_install:append() {
        install -d ${D}/dev
        mknod -m 622 ${D}/dev/console c 5 1
        mknod -m 666 ${D}/dev/null c 1 3
}

FILES:${PN} = "\
    /init \
"

FILES:${PN} += "\
    /dev \
"
