package defpackage;

import android.os.Bundle;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dssn extends dssx {
    private final Bundle a;
    private final dssp b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dssn(Bundle bundle, dssp dsspVar) {
        this.a = bundle;
        this.b = dsspVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dssx
    public final Bundle a() {
        return this.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dssx
    public final dssp b() {
        return this.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof dssx) {
            dssx dssxVar = (dssx) obj;
            Bundle bundle = this.a;
            if (bundle != null ? bundle.equals(dssxVar.a()) : dssxVar.a() == null) {
                dssxVar.c();
                dssxVar.d();
                if (this.b.equals(dssxVar.b())) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        Bundle bundle = this.a;
        return (((((bundle == null ? 0 : bundle.hashCode()) ^ 1000003) * (-721379959)) ^ 3) * 1000003) ^ this.b.hashCode();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "IntentBuilderParams{initialExtras=" + String.valueOf(this.a) + ", accountName=null, promoType=DIALOG, actionType=" + this.b.toString() + "}";
    }

    @Override // defpackage.dssx
    public final void c() {
    }

    @Override // defpackage.dssx
    public final void d() {
    }
}
