package defpackage;

import android.net.Uri;
import java.util.UUID;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class atuw implements atut {
    private static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/chatapi/groups/icon/upload/GroupIconUploaderImpl");
    private final couz b;
    private final bxoq c;
    private final ahkr d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public atuw(fcyh fcyhVar, couz couzVar, cova covaVar, ahkr ahkrVar, bxoq bxoqVar) {
        fcyhVar.getClass();
        couzVar.getClass();
        covaVar.getClass();
        ahkrVar.getClass();
        bxoqVar.getClass();
        this.b = couzVar;
        this.d = ahkrVar;
        this.c = bxoqVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.atut
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(aubq aubqVar, Uri uri, fcxy fcxyVar) throws Throwable {
        atuv atuvVar;
        if (fcxyVar instanceof atuv) {
            atuvVar = (atuv) fcxyVar;
            int i = atuvVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                atuvVar.c = i - Integer.MIN_VALUE;
            } else {
                atuvVar = new atuv(this, fcxyVar);
            }
        }
        Object objD = atuvVar.a;
        Object obj = fcyl.a;
        int i2 = atuvVar.c;
        if (i2 == 0) {
            fctl.b(objD);
            if (fdbq.f(uri, Uri.EMPTY)) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            bxoq bxoqVar = this.c;
            atuvVar.d = aubqVar;
            atuvVar.c = 1;
            objD = bxoqVar.d(uri, atuvVar);
            if (objD != obj) {
            }
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objD);
            return objD;
        }
        aubqVar = atuvVar.d;
        fctl.b(objD);
        Uri uri2 = (Uri) objD;
        if (uri2 == null) {
            ekrw ekrwVarJ = a.j();
            ekrwVarJ.X(eksq.a, "BugleGroupManagement");
            ((ekrd) ekrwVarJ.h("com/google/android/apps/messaging/shared/chatapi/groups/icon/upload/GroupIconUploaderImpl", "uploadGroupIcon", 56, "GroupIconUploaderImpl.kt")).q("Failed to resize group icon.");
            return new atuq(coid.FILE_TRANSFER_FAILURE_REASON_FAILED_TO_PREPARE_FILE);
        }
        atuvVar.d = null;
        atuvVar.c = 2;
        Object objB = b(uri2, aubqVar, atuvVar);
        return objB == obj ? obj : objB;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r8v2, resolved type: java.lang.Object */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x00b6, code lost:
    
        if (r2 != r4) goto L22;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Uri uri, aubq aubqVar, fcxy fcxyVar) throws Throwable {
        atuu atuuVar;
        atir atirVarA;
        aubq aubqVar2;
        cous cousVar;
        atup atupVar;
        couz couzVar;
        if (fcxyVar instanceof atuu) {
            atuuVar = (atuu) fcxyVar;
            int i = atuuVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                atuuVar.d = i - Integer.MIN_VALUE;
            } else {
                atuuVar = new atuu(this, fcxyVar);
            }
        }
        Object objC = atuuVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = atuuVar.d;
        if (i2 == 0) {
            fctl.b(objC);
            couz couzVar2 = this.b;
            eksp ekspVar = cous.h;
            couc coucVar = new couc();
            coucVar.e(uri);
            cous cousVarJ = coucVar.j();
            String string = UUID.randomUUID().toString();
            string.getClass();
            String strA = cova.a();
            strA.getClass();
            ahkr ahkrVar = this.d;
            atirVarA = atiq.a(string, strA);
            atup atupVar2 = atup.a;
            eqcb eqcbVarA = ahkrVar.a(aubqVar);
            atuuVar.e = aubqVar;
            atuuVar.a = couzVar2;
            atuuVar.g = (coud) cousVarJ;
            atuuVar.f = atirVarA;
            atuuVar.h = atupVar2;
            atuuVar.d = 1;
            Object objB = eqcbVarA.b(atuuVar);
            if (objB != fcylVar) {
                aubqVar2 = aubqVar;
                cousVar = cousVarJ;
                objC = objB;
                atupVar = atupVar2;
                couzVar = couzVar2;
            }
            return fcylVar;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objC);
            coyk coykVar = (coyk) objC;
            if (coykVar instanceof coyi) {
                aucj aucjVar = ((coyi) coykVar).a.a.c;
                if (aucjVar == null) {
                    aucjVar = aucj.a;
                }
                Uri uri2 = Uri.parse(aucjVar.f);
                ekrw ekrwVarH = a.h();
                ekrwVarH.X(eksq.a, "BugleGroupManagement");
                ekrd ekrdVar = (ekrd) ekrwVarH;
                ekrdVar.X(cqnc.ab, uri2);
                ((ekrd) ekrdVar.h("com/google/android/apps/messaging/shared/chatapi/groups/icon/upload/GroupIconUploaderImpl", "upload", 85, "GroupIconUploaderImpl.kt")).q("Icon upload succeeded.");
                uri2.getClass();
                return new atur(uri2);
            }
            if (!(coykVar instanceof coyj)) {
                ekrw ekrwVarI = a.i();
                ekrwVarI.X(eksq.a, "BugleGroupManagement");
                ((ekrd) ekrwVarI.h("com/google/android/apps/messaging/shared/chatapi/groups/icon/upload/GroupIconUploaderImpl", "upload", 105, "GroupIconUploaderImpl.kt")).t("Unexpected upload response type: %s", coykVar.getClass().getSimpleName());
                return new atuq(coid.FILE_TRANSFER_FAILURE_REASON_UNKNOWN);
            }
            atbq atbqVar = ((coyj) coykVar).a;
            ekrw ekrwVarJ = a.j();
            ekrwVarJ.X(eksq.a, "BugleGroupManagement");
            ekrd ekrdVar2 = (ekrd) ekrwVarJ.h("com/google/android/apps/messaging/shared/chatapi/groups/icon/upload/GroupIconUploaderImpl", "upload", 93, "GroupIconUploaderImpl.kt");
            atbd atbdVar = (atbd) atbqVar;
            Integer num = new Integer(atbdVar.b);
            coid coidVar = atbdVar.a;
            ekrdVar2.I("Icon upload failed. HTTP response code: %s, reason: %s, detailed error message: %s.", num, coidVar, atbqVar.k());
            coidVar.getClass();
            return new atuq(coidVar);
        }
        atup atupVar3 = atuuVar.h;
        atirVarA = atuuVar.f;
        coud coudVar = atuuVar.g;
        Object obj = atuuVar.a;
        aubq aubqVar3 = atuuVar.e;
        fctl.b(objC);
        atupVar = atupVar3;
        cousVar = coudVar;
        aubqVar2 = aubqVar3;
        couzVar = obj;
        eiju eijuVarB = couzVar.b(cousVar, atirVarA, atupVar, (evqs) objC, aubqVar2, true);
        eijuVarB.getClass();
        atuuVar.e = null;
        atuuVar.a = null;
        atuuVar.g = null;
        atuuVar.f = null;
        atuuVar.h = null;
        atuuVar.d = 2;
        objC = fdxs.c(eijuVarB, atuuVar);
    }
}
