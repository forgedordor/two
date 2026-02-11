package defpackage;

import com.google.android.material.tabs.TabLayout;
import java.util.Iterator;
import java.util.LinkedHashMap;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dnyk implements fdpm {
    final /* synthetic */ fdpm a;
    final /* synthetic */ dnyn b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dnyk(fdpm fdpmVar, dnyn dnynVar) {
        this.a = fdpmVar;
        this.b = dnynVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0118, code lost:
    
        if (r2.fO(r12, r0) != r1) goto L47;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r11v11, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v2, types: [fdpm] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        dnyj dnyjVar;
        fdev fdevVar;
        ?? r2;
        fdft fdftVar;
        if (fcxyVar instanceof dnyj) {
            dnyjVar = (dnyj) fcxyVar;
            int i = dnyjVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                dnyjVar.b = i - Integer.MIN_VALUE;
            } else {
                dnyjVar = new dnyj(this, fcxyVar);
            }
        }
        Object objD = dnyjVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = dnyjVar.b;
        if (i2 == 0) {
            fctl.b(objD);
            fdpm fdpmVar = this.a;
            fdev fdevVar2 = (fdev) obj;
            ekrd ekrdVar = (ekrd) dnyn.a.h().h("com/google/android/libraries/compose/emotify/ui/screen/EmotifyScreen$onViewCreated$6$invokeSuspend$$inlined$map$1$2", "emit", 148, "EmotifyScreen.kt");
            fdevVar2.getClass();
            Iterator itA = fdevVar2.a();
            int i3 = 0;
            while (itA.hasNext()) {
                itA.next();
                i3++;
                if (i3 < 0) {
                    fcva.l();
                }
            }
            ekrdVar.r("Screen refreshed with %d stickers.", i3);
            dnvi dnviVarB = this.b.b();
            dnyjVar.c = fdpmVar;
            dnyjVar.e = fdevVar2;
            dnyjVar.b = 1;
            objD = dnviVarB.d(dnyjVar);
            r2 = fdpmVar;
            fdevVar = fdevVar2;
            if (objD != fcylVar) {
            }
            return fcylVar;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objD);
            return fctx.a;
        }
        ?? r11 = dnyjVar.e;
        Object obj2 = dnyjVar.c;
        fctl.b(objD);
        r2 = obj2;
        fdevVar = r11;
        Iterable iterable = (Iterable) objD;
        LinkedHashMap linkedHashMap = new LinkedHashMap(fddu.f(fcwa.a(fcva.p(iterable, 10)), 16));
        for (Object obj3 : iterable) {
            linkedHashMap.put(((dnvg) obj3).a, obj3);
        }
        if (linkedHashMap.isEmpty()) {
            dnyn dnynVar = this.b;
            if (!dnynVar.bJ()) {
                dnynVar.r(true);
            }
            TabLayout tabLayoutE = this.b.e();
            tabLayoutE.getClass();
            tabLayoutE.setVisibility(true == linkedHashMap.isEmpty() ? 8 : 0);
            fdev fdevVarJ = fdey.j(fdevVar, dnyg.a);
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            fdftVar = new fdft((fdfu) fdevVarJ);
            while (fdftVar.hasNext()) {
                dnwt dnwtVar = (dnwt) fdftVar.next();
                dnvg dnvgVar = (dnvg) linkedHashMap.get(dnwtVar.a);
                if (dnvgVar != null) {
                    linkedHashMap2.put(dnwtVar, dnvgVar);
                }
            }
            dnyjVar.c = null;
            dnyjVar.e = null;
            dnyjVar.b = 2;
        }
        this.b.r(false);
        TabLayout tabLayoutE2 = this.b.e();
        tabLayoutE2.getClass();
        tabLayoutE2.setVisibility(true == linkedHashMap.isEmpty() ? 8 : 0);
        fdev fdevVarJ2 = fdey.j(fdevVar, dnyg.a);
        LinkedHashMap linkedHashMap22 = new LinkedHashMap();
        fdftVar = new fdft((fdfu) fdevVarJ2);
        while (fdftVar.hasNext()) {
        }
        dnyjVar.c = null;
        dnyjVar.e = null;
        dnyjVar.b = 2;
    }
}
