package defpackage;

import com.android.vcard.VCardConstants;

/* compiled from: PG */
/* loaded from: classes5.dex */
final class eugs extends euhl {
    private final String a;
    private final int b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public eugs(String str, int i) {
        if (str == null) {
            throw new NullPointerException("Null contactId");
        }
        this.a = str;
        this.b = i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.euhl
    public final String a() {
        return this.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.euhl
    public final int b() {
        return this.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof euhl) {
            euhl euhlVar = (euhl) obj;
            if (this.a.equals(euhlVar.a()) && this.b == euhlVar.b()) {
                return true;
            }
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return ((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        String str;
        switch (this.b) {
            case 1:
                str = "DISPLAY_NAME_STRUCTURED";
                break;
            case 2:
                str = "DISPLAY_NAME_UNSTRUCTURED";
                break;
            case 3:
                str = "GIVEN_NAME";
                break;
            case 4:
                str = "FAMILY_NAME";
                break;
            case 5:
                str = VCardConstants.PROPERTY_NICKNAME;
                break;
            case 6:
                str = "EMAIL_ADDRESS";
                break;
            case 7:
                str = "PHONE_NUMBER";
                break;
            case 8:
                str = "SOURCE_ID";
                break;
            case 9:
                str = "ACCOUNT_TYPE";
                break;
            default:
                str = "ACCOUNT_NAME";
                break;
        }
        return "ContactAttributeKey{contactId=" + this.a + ", type=" + str + "}";
    }
}
