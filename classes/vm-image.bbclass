# Copyright 2022, 2024, Technology Innovation Institute

inherit image vm-image-features

export IMAGE_BASENAME = "${PN}"

def vm_extract_details(d):
    import re

    m = re.match(r"^([^-]+)-image-vm([0-9]+)$", d.getVar("PN"))
    if m:
        d.setVar("VM_SYSTEM_NAME", m.group(1))
        d.setVar("VM_INDEX", m.group(2))

def vm_image_check_mandatory_vars(d):
    for var in ('VM_SYSTEM_NAME', 'VM_INDEX'):
        if not d.getVar(var):
            bb.fatal("You need to define %s in the config" % var)

python () {
    vm_extract_details(d)
    vm_image_check_mandatory_vars(d)
}

SUMMARY ?= "${VM_SYSTEM_NAME} ${VM_INDEX}"
