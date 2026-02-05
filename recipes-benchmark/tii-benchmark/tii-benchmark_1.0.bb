FILESEXTRAPATHS:prepend := "${THISDIR}/${PN}:"

LICENSE = "CLOSED"

SRC_URI += " \
    file://fio-benchmark \
    file://iperf3-benchmark \
    file://console-stress-test \
    file://screenrc-uservm \
    file://screenrc-drivervm \
"

S = "${UNPACKDIR}"

RDEPENDS:${PN} += " \
    e2fsprogs-mke2fs \
    fio \
    iperf3 \
"

do_install:append() {
    install -d ${D}${bindir}
    install -m 0755 ${S}/iperf3-benchmark ${D}${bindir}
    install -m 0755 ${S}/fio-benchmark ${D}${bindir}
    install -m 0755 ${S}/console-stress-test ${D}${bindir}

    install -d ${D}/home/root
    install -m 0755 ${S}/screenrc-uservm ${D}/home/root
    install -m 0755 ${S}/screenrc-drivervm ${D}/home/root
}

FILES:${PN} = "\
    ${bindir} \
    /home/root \
"
