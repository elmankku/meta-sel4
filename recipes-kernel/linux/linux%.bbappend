FILESEXTRAPATHS:prepend := "${THISDIR}/${PN}:${THISDIR}/files:"

KVM_FRAGMENTS = " \
    file://kvm.cfg \
"

SRC_URI += " \
    ${@bb.utils.contains('DISTRO_FEATURES', 'kvm', "${KVM_FRAGMENTS}", "", d)} \
"
