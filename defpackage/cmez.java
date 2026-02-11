package defpackage;

import j$.util.Optional;
import java.util.HashSet;
import java.util.Iterator;

/* compiled from: PG */
/* loaded from: classes8.dex */
final class cmez extends fcyz implements fdat {
    int a;
    final /* synthetic */ cmfa b;
    final /* synthetic */ String c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cmez(cmfa cmfaVar, String str, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.b = cmfaVar;
        this.c = str;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((cmez) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0113, code lost:
    
        if (r15 != r0) goto L25;
     */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        fctl.b(obj);
        if (i != 0) {
            if (i == 1) {
            }
            return Optional.ofNullable((aubq) obj);
        }
        cmfa cmfaVar = this.b;
        asnl asnlVar = (asnl) cmfaVar.b.b();
        asnlVar.getClass();
        String str = this.c;
        this.a = 1;
        obj = cmfaVar.b(asnlVar, str, this);
        if (obj != fcylVar) {
        }
        return fcylVar;
        cmfa cmfaVar2 = this.b;
        String str2 = this.c;
        this.a = 2;
        String strB = cqcv.b(str2);
        if (((cbcw) obj).e()) {
            cqce cqceVar = asnl.a;
            ekgb ekgbVarC = asnz.c(str2);
            ekgbVarC.getClass();
            HashSet hashSet = new HashSet();
            Iterator<E> it = ekgbVarC.iterator();
            while (it.hasNext()) {
                hashSet.add(((bswk) it.next()).o());
            }
            if (hashSet.isEmpty()) {
                ekrw ekrwVarH = cmfa.a.h();
                ekrwVarH.X(eksq.a, "Bugle");
                ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/shared/service/RbmBotIdResolverViaBotInfoServiceImpl", "processResponse", 95, "RbmBotIdResolverViaBotInfoServiceImpl.kt")).t("Bot was not resolved for: %s, fetch succeeded.", strB);
                cmfaVar2.d.l(str2, 3);
            } else if (hashSet.size() > 1) {
                ekrw ekrwVarJ = cmfa.a.j();
                ekrwVarJ.X(eksq.a, "Bugle");
                ((ekrd) ekrwVarJ.h("com/google/android/apps/messaging/shared/service/RbmBotIdResolverViaBotInfoServiceImpl", "processResponse", 100, "RbmBotIdResolverViaBotInfoServiceImpl.kt")).D("Multiple bots %s: %s --> fallback to SMS.", strB, hashSet);
                cmfaVar2.d.l(str2, 5);
            } else {
                Object objN = fcva.N(ekgbVarC);
                objN.getClass();
                bswk bswkVar = (bswk) objN;
                aubq aubqVarB = ((asqx) cmfaVar2.c.b()).b(bswkVar.o());
                aubqVarB.getClass();
                cmfaVar2.d.c(str2, bswkVar.o());
                ekrw ekrwVarH2 = cmfa.a.h();
                ekrwVarH2.X(eksq.a, "Bugle");
                ((ekrd) ekrwVarH2.h("com/google/android/apps/messaging/shared/service/RbmBotIdResolverViaBotInfoServiceImpl", "processResponse", 107, "RbmBotIdResolverViaBotInfoServiceImpl.kt")).D("Bot %s was resolved from: %s.", bswkVar.o(), strB);
                obj = aubqVarB;
            }
        } else {
            ekrw ekrwVarH3 = cmfa.a.h();
            ekrwVarH3.X(eksq.a, "Bugle");
            ((ekrd) ekrwVarH3.h("com/google/android/apps/messaging/shared/service/RbmBotIdResolverViaBotInfoServiceImpl", "processResponse", 88, "RbmBotIdResolverViaBotInfoServiceImpl.kt")).t("Bot was not resolved for: %s - fetch failed.", strB);
            cmfaVar2.d.l(str2, 5);
        }
        obj = null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new cmez(this.b, this.c, fcxyVar);
    }
}
