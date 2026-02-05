FILESEXTRAPATHS:prepend := "${THISDIR}/${PN}:"

LICENSE = "CLOSED"

SRC_URI += " \
    file://collect-traces.sh \
"
S = "${UNPACKDIR}"

RDEPENDS:${PN} += " \
    sel4-trace-support \
"

do_install:append() {
    install -d ${D}${bindir}
    install -m 0755 ${S}/collect-traces.sh ${D}${bindir}
}

FILES:${PN} = "\
    ${bindir} \
"
