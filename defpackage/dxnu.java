package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Process;
import android.os.UserManager;
import android.text.TextUtils;
import java.util.UUID;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dxnu implements dxnh {
    public static final eksp a = eksp.c("GnpSdk");
    private final Context b;
    private final eygg c;
    private final dxmz d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dxnu(Context context, eygg eyggVar, dxmz dxmzVar) {
        context.getClass();
        eyggVar.getClass();
        dxmzVar.getClass();
        this.b = context;
        this.c = eyggVar;
        this.d = dxmzVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00d9 A[Catch: dxna -> 0x010b, TryCatch #2 {dxna -> 0x010b, blocks: (B:2:0x0000, B:4:0x0047, B:5:0x0056, B:7:0x005d, B:8:0x0071, B:12:0x0079, B:14:0x007c, B:18:0x0083, B:20:0x0089, B:22:0x008f, B:30:0x00a9, B:33:0x00b7, B:42:0x00d9, B:39:0x00ca, B:43:0x00e8), top: B:52:0x0000 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    static /* synthetic */ dxft d(dxnu dxnuVar, boolean z, boolean z2, boolean z3, int i) throws NumberFormatException {
        SecurityException e;
        long jB;
        try {
            evfe evfeVar = (evfe) evff.a.createBuilder();
            evfeVar.getClass();
            evfr evfrVar = (evfr) evfs.a.createBuilder();
            evfrVar.getClass();
            Context context = dxnuVar.b;
            String packageName = context.getPackageName();
            packageName.getClass();
            evfrVar.copyOnWrite();
            evfs evfsVar = (evfs) evfrVar.instance;
            evfsVar.b |= 8;
            evfsVar.f = packageName;
            Object systemService = context.getSystemService("user");
            systemService.getClass();
            long serialNumberForUser = ((UserManager) systemService).getSerialNumberForUser(Process.myUserHandle());
            if (serialNumberForUser != -1) {
                evfrVar.copyOnWrite();
                evfs evfsVar2 = (evfs) evfrVar.instance;
                evfsVar2.b |= 16;
                evfsVar2.g = serialNumberForUser;
            }
            if (((z ? 1 : 0) & ((i & 1) ^ 1)) != 0) {
                String strC = dxnuVar.d.c();
                evfrVar.copyOnWrite();
                evfs evfsVar3 = (evfs) evfrVar.instance;
                evfsVar3.b |= 1;
                evfsVar3.c = strC;
            }
            if (((i & 2) == 0) & z2) {
                String strE = dxnuVar.e((i & 8) != 0);
                if (strE != null && strE.length() != 0) {
                    evfrVar.copyOnWrite();
                    evfs evfsVar4 = (evfs) evfrVar.instance;
                    evfsVar4.b |= 2;
                    evfsVar4.d = strE;
                }
            }
            if (((i & 4) == 0) & z3) {
                try {
                    jB = devd.b(context.getContentResolver(), "android_id", -1L);
                    if (jB == -1) {
                        try {
                            ((eksl) a.j()).q("Failed to get android ID.");
                        } catch (SecurityException e2) {
                            e = e2;
                            ((eksl) ((eksl) a.i()).g(e)).q("Exception reading GServices key.");
                            if (jB != -1) {
                            }
                            evsn evsnVarBuild = evfrVar.build();
                            evsnVarBuild.getClass();
                            evfeVar.copyOnWrite();
                            evff evffVar = (evff) evfeVar.instance;
                            evffVar.c = (evfs) evsnVarBuild;
                            evffVar.b = 1;
                            evsn evsnVarBuild2 = evfeVar.build();
                            evsnVarBuild2.getClass();
                            return new dxfx((evff) evsnVarBuild2);
                        }
                    }
                } catch (SecurityException e3) {
                    e = e3;
                    jB = -1;
                }
                if (jB != -1) {
                    evfrVar.copyOnWrite();
                    evfs evfsVar5 = (evfs) evfrVar.instance;
                    evfsVar5.b |= 4;
                    evfsVar5.e = jB;
                }
            }
            evsn evsnVarBuild3 = evfrVar.build();
            evsnVarBuild3.getClass();
            evfeVar.copyOnWrite();
            evff evffVar2 = (evff) evfeVar.instance;
            evffVar2.c = (evfs) evsnVarBuild3;
            evffVar2.b = 1;
            evsn evsnVarBuild22 = evfeVar.build();
            evsnVarBuild22.getClass();
            return new dxfx((evff) evsnVarBuild22);
        } catch (dxna e4) {
            return new dxnt(e4);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final synchronized String e(boolean z) {
        eygg eyggVar = this.c;
        String string = ((SharedPreferences) eyggVar.b()).getString("fetch_only_id", null);
        if (!TextUtils.isEmpty(string) || !z) {
            return string;
        }
        String string2 = UUID.randomUUID().toString();
        ((SharedPreferences) eyggVar.b()).edit().putString("fetch_only_id", string2).apply();
        return string2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dxnh
    public final dxft a(dxng dxngVar) {
        return d(this, dxngVar.a, dxngVar.b, dxngVar.c, 8);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dxnh
    public final dxft b(boolean z) throws NumberFormatException {
        dxft dxftVarD = d(this, false, z, z, 1);
        if (!(dxftVarD instanceof dxfx)) {
            return (dxfo) dxftVarD;
        }
        evcw evcwVar = (evcw) evcx.a.createBuilder();
        evcwVar.getClass();
        evff evffVar = (evff) ((dxfx) dxftVarD).a;
        evfs evfsVar = evffVar.b == 1 ? (evfs) evffVar.c : evfs.a;
        evdh evdhVar = (evdh) evdi.a.createBuilder();
        if ((evfsVar.b & 1) != 0) {
            String str = evfsVar.c;
            evdhVar.copyOnWrite();
            evdi evdiVar = (evdi) evdhVar.instance;
            str.getClass();
            evdiVar.b = 1 | evdiVar.b;
            evdiVar.c = str;
        }
        if ((evfsVar.b & 2) != 0) {
            String str2 = evfsVar.d;
            evdhVar.copyOnWrite();
            evdi evdiVar2 = (evdi) evdhVar.instance;
            str2.getClass();
            evdiVar2.b |= 2;
            evdiVar2.d = str2;
        }
        if ((evfsVar.b & 4) != 0) {
            long j = evfsVar.e;
            evdhVar.copyOnWrite();
            evdi evdiVar3 = (evdi) evdhVar.instance;
            evdiVar3.b |= 4;
            evdiVar3.e = j;
        }
        if ((evfsVar.b & 8) != 0) {
            String str3 = evfsVar.f;
            evdhVar.copyOnWrite();
            evdi evdiVar4 = (evdi) evdhVar.instance;
            str3.getClass();
            evdiVar4.b |= 8;
            evdiVar4.f = str3;
        }
        if ((evfsVar.b & 16) != 0) {
            long j2 = evfsVar.g;
            evdhVar.copyOnWrite();
            evdi evdiVar5 = (evdi) evdhVar.instance;
            evdiVar5.b |= 16;
            evdiVar5.g = j2;
        }
        evdi evdiVar6 = (evdi) evdhVar.build();
        evdiVar6.getClass();
        evcy.b(evdiVar6, evcwVar);
        return new dxfx(evcy.a(evcwVar));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dxnh
    public final void c() {
        eygg eyggVar = this.c;
        if (TextUtils.isEmpty(((SharedPreferences) eyggVar.b()).getString("fetch_only_id", null))) {
            return;
        }
        ((SharedPreferences) eyggVar.b()).edit().putString("fetch_only_id", UUID.randomUUID().toString()).apply();
    }
}
