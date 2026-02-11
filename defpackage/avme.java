package defpackage;

import android.provider.ContactsContract;
import com.google.android.apps.messaging.shared.datamodel.databasegen.tabledefinitions.ParticipantsTable;
import j$.util.function.Function$CC;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.function.Function;

/* compiled from: PG */
/* loaded from: classes6.dex */
final class avme extends fcyz implements fdat {
    Object a;
    Object b;
    Object c;
    Object d;
    Object e;
    Object f;
    Object g;
    int h;
    final /* synthetic */ avmg i;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public avme(avmg avmgVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.i = avmgVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((avme) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x00aa, code lost:
    
        r9.add(new java.lang.Long(r11.e()));
        r14 = r9.size();
        r9 = r9;
        r10 = r10;
        r11 = r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x00cc, code lost:
    
        if (r14 < ((java.lang.Number) r2.e.b()).longValue()) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x00ce, code lost:
    
        r19.a = r13;
        r19.b = r10;
        r19.c = r2;
        r19.d = r11;
        r19.e = r12;
        r19.f = r9;
        r19.g = r12;
        r19.h = 1;
        r6 = r2.d(r9, r19);
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x00e5, code lost:
    
        if (r6 == r0) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x00e7, code lost:
    
        r14 = r13;
        r13 = r2;
        r2 = r12;
        r9 = r9;
        r10 = r10;
        r11 = r11;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0083 A[Catch: all -> 0x0026, TryCatch #1 {all -> 0x0026, blocks: (B:6:0x001f, B:36:0x014c, B:38:0x0157, B:40:0x015d, B:41:0x0172, B:27:0x00ea, B:28:0x00f4, B:17:0x007d, B:19:0x0083, B:21:0x008d, B:22:0x00aa, B:24:0x00ce, B:31:0x0126, B:33:0x012c, B:30:0x010c, B:16:0x006a), top: B:51:0x000f }] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0126 A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r0v20, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v10, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v13, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v10, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v9, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r13v10, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v15, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v19, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v21, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v3, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v10, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v9, types: [java.lang.Object] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x00cc -> B:28:0x00f4). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x00e7 -> B:27:0x00ea). Please report as a decompilation issue!!! */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        Throwable th;
        dqqj dqqjVar;
        LinkedHashSet linkedHashSet;
        fdcg fdcgVar;
        avmg avmgVar;
        LinkedHashSet linkedHashSet2;
        brzj brzjVar;
        dqqj dqqjVar2;
        Object objD;
        avmg avmgVar2;
        ?? r7;
        LinkedHashSet linkedHashSet3;
        fdcg fdcgVar2;
        brzj brzjVar2;
        dqqj dqqjVar3;
        dqqj dqqjVar4;
        LinkedHashSet linkedHashSet4;
        fcyl fcylVar = fcyl.a;
        int i = this.h;
        try {
            if (i == 0) {
                fctl.b(obj);
                fdcg fdcgVar3 = new fdcg();
                bsbo bsboVarE = ParticipantsTable.e();
                bsboVarE.A("WorkProfileContactsSyncPeriodicWorker#syncDeleted");
                bsboVarE.h(new Function() { // from class: avmd
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    /* renamed from: andThen */
                    public final /* synthetic */ Function mo536andThen(Function function) {
                        return Function$CC.$default$andThen(this, function);
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    public final Object apply(Object obj2) {
                        bsbx bsbxVar = (bsbx) obj2;
                        bsbxVar.o(true);
                        return bsbxVar;
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    public final /* synthetic */ Function compose(Function function) {
                        return Function$CC.$default$compose(this, function);
                    }
                });
                dqqj dqqjVarP = bsboVarE.b().p();
                avmg avmgVar3 = this.i;
                brzj brzjVar3 = (brzj) dqqjVarP;
                linkedHashSet = new LinkedHashSet();
                fdcgVar = fdcgVar3;
                avmgVar = avmgVar3;
                linkedHashSet2 = new LinkedHashSet();
                dqqjVar2 = dqqjVarP;
                brzjVar = brzjVar3;
                while (true) {
                    if (!brzjVar.moveToNext()) {
                    }
                    ekrw ekrwVarE = avmg.a.e();
                    ekrwVarE.X(eksq.a, "BugleWorkContactsSync");
                    ((ekrd) ekrwVarE.h("com/google/android/apps/messaging/shared/contacts/sync/workprofile/WorkProfileContactsSyncImpl$syncDeletedContactsToRecipients$2$1$1", "invokeSuspend", 78, "WorkProfileContactsSyncImpl.kt")).t("Non-enterprise participant with ID %s returned by query", brzjVar.o());
                }
                return fcylVar;
            }
            if (i != 1) {
                ?? r0 = this.f;
                ?? r2 = this.e;
                r7 = this.d;
                ?? r9 = this.c;
                ?? r10 = this.b;
                ?? r11 = this.a;
                fctl.b(obj);
                objD = obj;
                linkedHashSet4 = r0;
                linkedHashSet3 = r2;
                avmgVar2 = r9;
                dqqjVar4 = r10;
                fdcgVar2 = r11;
                linkedHashSet4.addAll((Collection) objD);
                linkedHashSet = linkedHashSet3;
                avmgVar = avmgVar2;
                fdcgVar = fdcgVar2;
                brzjVar2 = r7;
                dqqjVar3 = dqqjVar4;
                if (fcva.ay(linkedHashSet)) {
                    avmgVar.i(linkedHashSet);
                    fdcgVar.a += linkedHashSet.size();
                }
                avmgVar.h("Bugle.Contacts.Sync.Work.SyncedRecipients.Count", brzjVar2.getCount());
                fczl.a(dqqjVar3, null);
                ekrw ekrwVarH = avmg.a.h();
                ekrwVarH.X(eksq.a, "BugleWorkContactsSync");
                fdcg fdcgVar4 = fdcgVar;
                ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/shared/contacts/sync/workprofile/WorkProfileContactsSyncImpl$syncDeletedContactsToRecipients$2$1$1", "invokeSuspend", 105, "WorkProfileContactsSyncImpl.kt")).r("Queued %d contacts for deletion.", fdcgVar4.a);
                this.i.h("Bugle.Contacts.Sync.Work.DeletedContacts.Count", fdcgVar4.a);
                return fctx.a;
            }
            ?? r22 = this.g;
            ?? r92 = this.f;
            ?? r102 = this.e;
            ?? r112 = this.d;
            ?? r12 = this.c;
            ?? r13 = this.b;
            ?? r14 = this.a;
            try {
                fctl.b(obj);
                linkedHashSet = r102;
                dqqj dqqjVar5 = r13;
                avmg avmgVar4 = r12;
                Object objD2 = obj;
                LinkedHashSet linkedHashSet5 = r22;
                LinkedHashSet linkedHashSet6 = r92;
                brzj brzjVar4 = r112;
                fdcg fdcgVar5 = r14;
                linkedHashSet5.addAll((Collection) objD2);
                linkedHashSet6.clear();
                avmgVar = avmgVar4;
                fdcgVar = fdcgVar5;
                LinkedHashSet linkedHashSet7 = linkedHashSet6;
                dqqj dqqjVar6 = dqqjVar5;
                brzj brzjVar5 = brzjVar4;
                linkedHashSet2 = linkedHashSet7;
                dqqjVar2 = dqqjVar6;
                brzjVar = brzjVar5;
                if (linkedHashSet.size() >= ((Number) avmgVar.e.b()).longValue()) {
                    avmgVar.i(linkedHashSet);
                    fdcgVar.a += linkedHashSet.size();
                    linkedHashSet.clear();
                    linkedHashSet2 = linkedHashSet7;
                    dqqjVar2 = dqqjVar6;
                    brzjVar = brzjVar5;
                }
                while (true) {
                    if (!brzjVar.moveToNext()) {
                        dqqjVar3 = dqqjVar2;
                        brzjVar2 = brzjVar;
                        if (fcva.ay(linkedHashSet2)) {
                            this.a = fdcgVar;
                            this.b = dqqjVar2;
                            this.c = avmgVar;
                            this.d = brzjVar;
                            this.e = linkedHashSet;
                            this.f = linkedHashSet;
                            this.g = null;
                            this.h = 2;
                            objD = avmgVar.d(linkedHashSet2, this);
                            if (objD != fcylVar) {
                                avmgVar2 = avmgVar;
                                r7 = brzjVar;
                                LinkedHashSet linkedHashSet8 = linkedHashSet;
                                linkedHashSet3 = linkedHashSet8;
                                fdcgVar2 = fdcgVar;
                                linkedHashSet4 = linkedHashSet8;
                                dqqjVar4 = dqqjVar2;
                            }
                        }
                    } else {
                        if (ContactsContract.Contacts.isEnterpriseContactId(brzjVar.e())) {
                            break;
                        }
                        ekrw ekrwVarE2 = avmg.a.e();
                        ekrwVarE2.X(eksq.a, "BugleWorkContactsSync");
                        ((ekrd) ekrwVarE2.h("com/google/android/apps/messaging/shared/contacts/sync/workprofile/WorkProfileContactsSyncImpl$syncDeletedContactsToRecipients$2$1$1", "invokeSuspend", 78, "WorkProfileContactsSyncImpl.kt")).t("Non-enterprise participant with ID %s returned by query", brzjVar.o());
                    }
                }
                return fcylVar;
            } catch (Throwable th2) {
                th = th2;
                dqqjVar = r13;
                try {
                    throw th;
                } catch (Throwable th3) {
                    fczl.a(dqqjVar, th);
                    throw th3;
                }
            }
        } catch (Throwable th4) {
            th = th4;
            dqqjVar = dqqjVar3;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new avme(this.i, fcxyVar);
    }
}
