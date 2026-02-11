package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
final class wug implements fdpm {
    final /* synthetic */ wul a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public wug(wul wulVar) {
        this.a = wulVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Method merged with bridge method: fO(Ljava/lang/Object;Lfcxy;)Ljava/lang/Object; */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpm
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(wtz wtzVar, fcxy fcxyVar) throws Throwable {
        wuf wufVar;
        if (fcxyVar instanceof wuf) {
            wufVar = (wuf) fcxyVar;
            int i = wufVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                wufVar.c = i - Integer.MIN_VALUE;
            } else {
                wufVar = new wuf(this, fcxyVar);
            }
        }
        Object obj = wufVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = wufVar.c;
        if (i2 == 0) {
            fctl.b(obj);
            boolean z = wtzVar.a;
            boolean z2 = wtzVar.b;
            ekrg ekrgVar = wul.a;
            ekrw ekrwVarE = ekrgVar.e();
            ekrz ekrzVar = eksq.a;
            ekrwVarE.X(ekrzVar, "BugleComposeRow2");
            ((ekrd) ekrwVarE.h("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/draft/encryption/DraftEncryptor$start$1$4", "emit", 45, "DraftEncryptor.kt")).H("DraftEncryptor isModified %b, isEncrypted %b", z, z2);
            if (z) {
                if (!z2) {
                    wue wueVar = new wue(this.a.d);
                    wufVar.c = 1;
                    if (fdtc.a(wueVar, wufVar) == fcylVar) {
                        return fcylVar;
                    }
                }
            } else if (z2) {
                ekrw ekrwVarH = ekrgVar.h();
                ekrwVarH.X(ekrzVar, "BugleComposeRow2");
                ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/draft/encryption/DraftEncryptor$start$1$4", "emit", 48, "DraftEncryptor.kt")).q("Draft isn't modified but is encrypted: removing encryption");
                wul wulVar = this.a;
                wulVar.c.c(new fdap() { // from class: wua
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdap
                    public final Object invoke(Object obj2) {
                        vvw vvwVar = (vvw) obj2;
                        vvwVar.getClass();
                        return vvw.c(vvwVar, null, null, null, false, null, null, false, 0, null, 1919);
                    }
                });
            }
            return fctx.a;
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        fctl.b(obj);
        ekrw ekrwVarH2 = wul.a.h();
        ekrwVarH2.X(eksq.a, "BugleComposeRow2");
        ((ekrd) ekrwVarH2.h("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/draft/encryption/DraftEncryptor$start$1$4", "emit", 57, "DraftEncryptor.kt")).q("Draft is modified, not encrypted, and encryption is supported: adding encryption");
        wul wulVar2 = this.a;
        wulVar2.c.c(new fdap() { // from class: wub
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdap
            public final Object invoke(Object obj2) {
                vvw vvwVar = (vvw) obj2;
                vvwVar.getClass();
                return vvw.c(vvwVar, null, null, null, false, null, null, true, 0, null, 1919);
            }
        });
        return fctx.a;
    }
}
