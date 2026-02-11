package defpackage;

import com.google.android.apps.messaging.shared.api.messaging.recipient.ResolvedRecipient;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class cvpd extends fcyz implements fdau {
    boolean a;
    int b;
    /* synthetic */ Object c;
    /* synthetic */ Object d;
    final /* synthetic */ cvph e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cvpd(cvph cvphVar, fcxy fcxyVar) {
        super(3, fcxyVar);
        this.e = cvphVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdau
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2, Object obj3) {
        cvpd cvpdVar = new cvpd(this.e, (fcxy) obj3);
        cvpdVar.c = (ekgb) obj;
        cvpdVar.d = (ajlk) obj2;
        return cvpdVar.b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r4v0, resolved type: cvph */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:16:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00ad  */
    /* JADX WARN: Type inference failed for: r1v1, types: [ajlk, java.lang.Object] */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        ResolvedRecipient resolvedRecipient;
        Object objC;
        boolean z;
        fcyl fcylVar = fcyl.a;
        int i = this.b;
        if (i == 0) {
            fctl.b(obj);
            ekgb ekgbVar = (ekgb) this.c;
            ?? r1 = this.d;
            cvph cvphVar = this.e;
            this.c = null;
            this.b = 1;
            obj = cvphVar.b(ekgbVar, r1, this);
            if (obj != fcylVar) {
            }
            return fcylVar;
        }
        if (i != 1) {
            if (i != 2) {
                z = this.a;
                resolvedRecipient = (ResolvedRecipient) this.c;
                fctl.b(obj);
                Boolean bool = (Boolean) obj;
                boolean zBooleanValue = bool.booleanValue();
                ekrw ekrwVarH = cvph.a.h();
                ekrwVarH.X(eksq.a, "BugleBanners");
                ekrd ekrdVar = (ekrd) ekrwVarH;
                ekrdVar.X(cvoy.f, Boolean.valueOf(!z));
                ekrdVar.X(cvoy.g, bool);
                ((ekrd) ekrdVar.h("com/google/android/apps/messaging/ui/conversation/banners2o/addcontact/dataservice2/AddContactBanner2DataServiceImpl$getAddContactBanner2LoadedDataFlow$1$1", "invokeSuspend", 75, "AddContactBanner2DataServiceImpl.kt")).q("Add contact banner is dismissed and first incoming");
                boolean z2 = resolvedRecipient == null && z && zBooleanValue;
                return new cvpk(resolvedRecipient, z2, !z2 && cvph.e(resolvedRecipient));
            }
            resolvedRecipient = (ResolvedRecipient) this.c;
            fctl.b(obj);
            boolean zBooleanValue2 = ((Boolean) obj).booleanValue();
            cvph cvphVar2 = this.e;
            this.c = resolvedRecipient;
            this.a = zBooleanValue2;
            this.b = 3;
            objC = cvphVar2.c(this);
            if (objC != fcylVar) {
                z = zBooleanValue2;
                obj = objC;
                Boolean bool2 = (Boolean) obj;
                boolean zBooleanValue3 = bool2.booleanValue();
                ekrw ekrwVarH2 = cvph.a.h();
                ekrwVarH2.X(eksq.a, "BugleBanners");
                ekrd ekrdVar2 = (ekrd) ekrwVarH2;
                ekrdVar2.X(cvoy.f, Boolean.valueOf(!z));
                ekrdVar2.X(cvoy.g, bool2);
                ((ekrd) ekrdVar2.h("com/google/android/apps/messaging/ui/conversation/banners2o/addcontact/dataservice2/AddContactBanner2DataServiceImpl$getAddContactBanner2LoadedDataFlow$1$1", "invokeSuspend", 75, "AddContactBanner2DataServiceImpl.kt")).q("Add contact banner is dismissed and first incoming");
                if (resolvedRecipient == null) {
                }
                return new cvpk(resolvedRecipient, z2, !z2 && cvph.e(resolvedRecipient));
            }
            return fcylVar;
        }
        fctl.b(obj);
        cvph cvphVar3 = this.e;
        ResolvedRecipient resolvedRecipient2 = (ResolvedRecipient) obj;
        this.c = resolvedRecipient2;
        this.b = 2;
        Object objD = cvphVar3.d(this);
        if (objD != fcylVar) {
            resolvedRecipient = resolvedRecipient2;
            obj = objD;
            boolean zBooleanValue22 = ((Boolean) obj).booleanValue();
            cvph cvphVar22 = this.e;
            this.c = resolvedRecipient;
            this.a = zBooleanValue22;
            this.b = 3;
            objC = cvphVar22.c(this);
            if (objC != fcylVar) {
            }
        }
        return fcylVar;
    }
}
