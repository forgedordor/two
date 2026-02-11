package defpackage;

import java.util.Arrays;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final /* synthetic */ class eacy {
    public final /* synthetic */ eada a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [eadd.a(dzyn):eadb] */
    public /* synthetic */ eacy(eada eadaVar) {
        this.a = eadaVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean a(String str, String str2) {
        eadb[] eadbVarArrA = this.a.a(str);
        if (eadbVarArrA == null || eadbVarArrA.length == 0) {
            return false;
        }
        if (!str2.equals("")) {
            return Arrays.binarySearch(eadbVarArrA, str2) >= 0;
        }
        eadb eadbVar = eadbVarArrA[0];
        eada eadaVar = eadb.a;
        return eadbVar.e.equals("");
    }
}
