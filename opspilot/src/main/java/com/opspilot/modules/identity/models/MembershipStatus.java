package com.opspilot.modules.identity.models;

import com.opspilot.core.StringTransform;

public enum MembershipStatus {
    INVITED("INVITED"),
    ACTIVE("ACTIVE"),
    SUSPENDED("SUSPENDED"),
    LEFT("LEFT");

    private final String status;
    MembershipStatus(String status) {
        this.status= status;
    }

    public String getMembershipStatusName() {
        return status;
    }

    public static MembershipStatus of(String value) {
        return StringTransform.tranformClassStatus(MembershipStatus.class, value, 
                "Membership status invalid valud"
        );
    }
}
