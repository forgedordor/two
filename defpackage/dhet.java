package defpackage;

import android.content.Intent;
import android.os.Bundle;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dhet {
    private ewkl a = null;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static Intent a(ewkl ewklVar) {
        Intent intent = new Intent();
        int i = ewklVar.c;
        int iA = ewry.a(i);
        if (iA != 0 && iA == 2) {
            intent.setAction("com.google.android.ims.SIM_LOADED");
            Bundle bundle = new Bundle();
            bundle.putBoolean("SIM_CHANGED", ewklVar.d);
            intent.putExtras(bundle);
            return intent;
        }
        int iA2 = ewry.a(i);
        if (iA2 != 0 && iA2 == 3) {
            intent.setAction("com.google.android.ims.SIM_ABSENT");
        }
        return intent;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final synchronized Intent b() {
        ewkl ewklVar = this.a;
        if (ewklVar == null) {
            return null;
        }
        return a(ewklVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final synchronized ewkl c() {
        return this.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    final synchronized String d() {
        String str;
        ewkl ewklVar = this.a;
        if (ewklVar == null) {
            str = "UNKNOWN";
        } else {
            int i = ewklVar.c;
            int iA = ewry.a(i);
            if (iA != 0 && iA == 2) {
                str = "LOADED";
            } else {
                int iA2 = ewry.a(i);
                if (iA2 != 0 && iA2 == 3) {
                    str = "ABSENT";
                }
            }
        }
        return str;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final synchronized void e(ewkl ewklVar) {
        ewkk ewkkVar = (ewkk) ewkl.a.createBuilder();
        int iA = ewry.a(ewklVar.c);
        int i = 1;
        if (iA == 0) {
            iA = 1;
        }
        ewkkVar.copyOnWrite();
        ewkl ewklVar2 = (ewkl) ewkkVar.instance;
        ewklVar2.c = iA - 1;
        ewklVar2.b |= 1;
        String str = ewklVar.f;
        ewkkVar.copyOnWrite();
        ewkl ewklVar3 = (ewkl) ewkkVar.instance;
        str.getClass();
        ewklVar3.b |= 8;
        ewklVar3.f = str;
        int iA2 = ewrw.a(ewklVar.e);
        if (iA2 != 0) {
            i = iA2;
        }
        ewkkVar.copyOnWrite();
        ewkl ewklVar4 = (ewkl) ewkkVar.instance;
        ewklVar4.e = i - 1;
        ewklVar4.b |= 4;
        this.a = (ewkl) ewkkVar.build();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean f() {
        return "LOADED".equals(d());
    }
}
