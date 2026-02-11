package defpackage;

import java.io.File;
import java.util.HashMap;
import java.util.regex.Pattern;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class eadt {
    public static final /* synthetic */ int a = 0;
    private static final eclu b = new eclu(eabk.a);
    private static final Object c = new Object();
    private static volatile ecjl d = null;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static ecjh a(dzyn dzynVar) {
        ecji ecjiVarH = ecjj.h();
        Pattern pattern = ecfb.a;
        ecfa ecfaVar = new ecfa(dzynVar.d);
        ecfaVar.f("phenotype");
        ecfaVar.g("all_accounts.pb");
        ecjiVarH.f(ecfaVar.a());
        ecjiVarH.e(eabk.a);
        ecjiVarH.d(b);
        ecjiVarH.c();
        ecjj ecjjVarA = ecjiVarH.a();
        ecjl ecjlVar = d;
        if (ecjlVar == null) {
            synchronized (c) {
                ecjlVar = d;
                if (ecjlVar == null) {
                    eclv eclvVar = eclv.a;
                    HashMap map = new HashMap();
                    eosd eosdVarE = dzynVar.e();
                    ecev ecevVarC = dzynVar.c();
                    ecjm.a(eckx.a, map);
                    ecjl ecjlVar2 = new ecjl(eosdVarE, ecevVarC, eclvVar, map);
                    d = ecjlVar2;
                    ecjlVar = ecjlVar2;
                }
            }
        }
        return ecjlVar.a(ecjjVarA);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean b(File file) {
        File[] fileArrListFiles;
        if (file.isDirectory() && (fileArrListFiles = file.listFiles()) != null) {
            boolean z = true;
            for (File file2 : fileArrListFiles) {
                z = z && b(file2);
            }
            if (z) {
            }
        } else if (file.delete()) {
            return true;
        }
        return false;
    }
}
