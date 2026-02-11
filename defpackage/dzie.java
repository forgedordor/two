package defpackage;

import android.util.Log;
import java.util.logging.Level;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dzie extends ekuc {
    private final dzik a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dzie(dzik dzikVar) {
        super("");
        this.a = dzikVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0051  */
    @Override // defpackage.ekta
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(eksx eksxVar) {
        dzhz dzhzVar;
        dzic dzicVar;
        int i;
        Long l;
        Boolean bool = (Boolean) eksxVar.i().d(dzhy.a);
        if (bool == null || !bool.booleanValue()) {
            dzhzVar = null;
        } else {
            ekub ekubVarJ = eksxVar.j();
            String string = ekubVarJ == null ? eksxVar.k().toString() : ekubVarJ.b;
            String strE = eksxVar.e().e();
            if (strE != null && (l = (Long) eksxVar.i().d(dzhy.c)) != null) {
                dzhzVar = new dzhz(eksxVar.m(), string, strE, l.longValue());
            }
        }
        if (eksxVar.j() == null) {
            dzicVar = new dzic(eksxVar.e().b(), eksxVar.e().d(), eksxVar.e().a(), eksxVar.d(), dzhzVar);
        } else {
            Object[] objArrS = eksxVar.S();
            int i2 = 0;
            for (Object obj : objArrS) {
                if (dzic.a(obj)) {
                    i2++;
                }
            }
            if (i2 == 0) {
                dzicVar = new dzic(eksxVar.e().b(), eksxVar.e().d(), eksxVar.e().a(), eksxVar.d(), dzhzVar);
            } else {
                int[] iArr = new int[i2];
                String[] strArr = new String[i2];
                int i3 = 0;
                for (int i4 = 0; i4 < objArrS.length; i4++) {
                    Object obj2 = objArrS[i4];
                    if (dzic.a(obj2)) {
                        iArr[i3] = i4;
                        strArr[i3] = obj2 == null ? "null" : ((dzit) obj2).b();
                        i3++;
                    }
                }
                dzicVar = new dzic(eksxVar.e().b(), eksxVar.e().d(), eksxVar.e().a(), eksxVar.d(), iArr, strArr, dzhzVar);
            }
        }
        dzil dzilVar = (dzil) this.a.a.get();
        int i5 = dzilVar.b;
        dzilVar.a.set(i5 % 20, dzicVar);
        if (i5 == Integer.MAX_VALUE) {
            int i6 = dzilVar.d;
            i = 28;
        } else {
            i = i5 + 1;
        }
        dzilVar.b = i;
        dzilVar.c = i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ekta
    public final boolean c(Level level) {
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ekuc, defpackage.ekta
    public final void g(RuntimeException runtimeException, eksx eksxVar) {
        Log.e("PrimesFloggerBackend", "Internal logging error", runtimeException);
    }
}
