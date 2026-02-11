package com.google.android.ims.rcsservice.businessinfo;

/* compiled from: PG */
/* renamed from: com.google.android.ims.rcsservice.businessinfo.$AutoValue_BusinessInfoProperty, reason: invalid class name */
/* loaded from: classes4.dex */
abstract class C$AutoValue_BusinessInfoProperty extends BusinessInfoProperty {
    private final String header;
    private final int importance;
    private final int propertyType;
    private final String subHeader;
    private final String value;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public C$AutoValue_BusinessInfoProperty(int i, String str, String str2, String str3, int i2) {
        this.propertyType = i;
        if (str == null) {
            throw new NullPointerException("Null value");
        }
        this.value = str;
        this.header = str2;
        this.subHeader = str3;
        this.importance = i2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public boolean equals(Object obj) {
        String str;
        String str2;
        if (obj == this) {
            return true;
        }
        if (obj instanceof BusinessInfoProperty) {
            BusinessInfoProperty businessInfoProperty = (BusinessInfoProperty) obj;
            if (this.propertyType == businessInfoProperty.getPropertyType() && this.value.equals(businessInfoProperty.getValue()) && ((str = this.header) != null ? str.equals(businessInfoProperty.getHeader()) : businessInfoProperty.getHeader() == null) && ((str2 = this.subHeader) != null ? str2.equals(businessInfoProperty.getSubHeader()) : businessInfoProperty.getSubHeader() == null) && this.importance == businessInfoProperty.getImportance()) {
                return true;
            }
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // com.google.android.ims.rcsservice.businessinfo.BusinessInfoProperty
    public String getHeader() {
        return this.header;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // com.google.android.ims.rcsservice.businessinfo.BusinessInfoProperty
    public int getImportance() {
        return this.importance;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // com.google.android.ims.rcsservice.businessinfo.BusinessInfoProperty
    public int getPropertyType() {
        return this.propertyType;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // com.google.android.ims.rcsservice.businessinfo.BusinessInfoProperty
    public String getSubHeader() {
        return this.subHeader;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // com.google.android.ims.rcsservice.businessinfo.BusinessInfoProperty
    public String getValue() {
        return this.value;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public int hashCode() {
        int iHashCode = ((this.propertyType ^ 1000003) * 1000003) ^ this.value.hashCode();
        String str = this.header;
        int iHashCode2 = ((iHashCode * 1000003) ^ (str == null ? 0 : str.hashCode())) * 1000003;
        String str2 = this.subHeader;
        return ((iHashCode2 ^ (str2 != null ? str2.hashCode() : 0)) * 1000003) ^ this.importance;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public String toString() {
        return "BusinessInfoProperty{propertyType=" + this.propertyType + ", value=" + this.value + ", header=" + this.header + ", subHeader=" + this.subHeader + ", importance=" + this.importance + "}";
    }
}
