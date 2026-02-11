package defpackage;

/* compiled from: PG */
/* loaded from: classes7.dex */
final class bwiu extends fcyz implements fdat {
    Object a;
    int b;
    final /* synthetic */ bwiv c;
    final /* synthetic */ ezjj d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bwiu(bwiv bwivVar, ezjj ezjjVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.c = bwivVar;
        this.d = ezjjVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((bwiu) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x00a6, code lost:
    
        if (defpackage.fdxs.c(r11, r10) == r3) goto L27;
     */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        eznm eznmVar;
        fely felyVarB;
        Object obj2;
        fcyl fcylVar = fcyl.a;
        int i = this.b;
        if (i == 0) {
            fctl.b(obj);
            ezjj ezjjVar = this.d;
            try {
                eznmVar = (eznm) evsn.parseFrom(eznm.a, ezjjVar.e);
                eznmVar.getClass();
                felyVarB = fely.b(eznmVar.d);
                if (felyVarB == null) {
                    felyVarB = fely.UNRECOGNIZED;
                }
            } catch (evtj e) {
                ekrw ekrwVarJ = bwiv.a.j();
                ekrwVarJ.X(eksq.a, "BugleE2eeEtouffee");
                ((ekrd) ekrwVarJ.h("com/google/android/apps/messaging/shared/datamodel/etouffee/impl/NeedPreKeysInboxMessageHandlerVersion2", "shouldUploadPreKeys", 64, "NeedPreKeysInboxMessageHandlerVersion2.kt")).t("Failed to parse UserDataMessage", e);
            }
            if (felyVarB != fely.NEED_PRE_KEYS_PUSH) {
                ekrw ekrwVarJ2 = bwiv.a.j();
                ekrwVarJ2.X(eksq.a, "BugleE2eeEtouffee");
                ekrd ekrdVar = (ekrd) ekrwVarJ2.h("com/google/android/apps/messaging/shared/datamodel/etouffee/impl/NeedPreKeysInboxMessageHandlerVersion2", "shouldUploadPreKeys", 61, "NeedPreKeysInboxMessageHandlerVersion2.kt");
                fely felyVarB2 = fely.b(eznmVar.d);
                if (felyVarB2 == null) {
                    felyVarB2 = fely.UNRECOGNIZED;
                }
                ekrdVar.t("Unexpected UserData message with type: [%s]", felyVarB2.name());
                return true;
            }
            ekrw ekrwVarH = bwiv.a.h();
            ekrwVarH.X(eksq.a, "BugleE2eeEtouffee");
            ekrd ekrdVar2 = (ekrd) ekrwVarH;
            ekrz ekrzVar = cqnc.I;
            ezol ezolVar = ezjjVar.i;
            if (ezolVar == null) {
                ezolVar = ezol.a;
            }
            ekrdVar2.X(ekrzVar, ezolVar.c);
            ((ekrd) ekrdVar2.h("com/google/android/apps/messaging/shared/datamodel/etouffee/impl/NeedPreKeysInboxMessageHandlerVersion2", "shouldUploadPreKeys", 56, "NeedPreKeysInboxMessageHandlerVersion2.kt")).q("Received needs prekeys push");
            ezol ezolVar2 = ezjjVar.i;
            if (ezolVar2 == null) {
                ezolVar2 = ezol.a;
            }
            String str = ezolVar2.c;
            str.getClass();
            eiju eijuVarE = ((cejj) this.c.c.b()).e(str, 14);
            eijuVarE.getClass();
            this.a = str;
            this.b = 1;
            Object objC = fdxs.c(eijuVarE, this);
            if (objC != fcylVar) {
                obj2 = str;
                obj = objC;
            }
            return fcylVar;
        }
        if (i != 1) {
            obj2 = this.a;
            fctl.b(obj);
            ((bwjg) this.c.b.b()).a((String) obj2);
            return true;
        }
        obj2 = this.a;
        fctl.b(obj);
        eiju eijuVarN = ((cejg) obj).o().n(cevp.LOW_PREKEYS);
        this.a = obj2;
        this.b = 2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new bwiu(this.c, this.d, fcxyVar);
    }
}
