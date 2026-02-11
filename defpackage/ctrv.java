package defpackage;

import com.google.android.apps.messaging.shared.api.messaging.conversation.ConversationId;
import com.google.android.apps.messaging.shared.api.messaging.conversation.bugle.BugleConversationId;
import com.google.android.apps.messaging.shared.api.messaging.conversation.bugle.DefaultConversation;
import com.google.android.apps.messaging.startchat.chip.ChipData;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class ctrv extends fcyz implements fdat {
    int a;
    final /* synthetic */ ctsy b;
    final /* synthetic */ List c;
    Object d;
    Object e;
    Object f;
    int g;
    int h;
    final /* synthetic */ cudx i;
    private /* synthetic */ Object j;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ctrv(fcxy fcxyVar, ctsy ctsyVar, List list, cudx cudxVar) {
        super(2, fcxyVar);
        this.b = ctsyVar;
        this.c = list;
        this.i = cudxVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((ctrv) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:109:0x023f */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:110:0x0012 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:116:? */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:20:0x004e */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:91:0x0209 */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x011c, code lost:
    
        if (r15 != r0) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x022e, code lost:
    
        if (r15 == r0) goto L112;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Path cross not found for [B:4:0x0014, B:27:0x005d], limit reached: 122 */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0108 A[Catch: all -> 0x004e, TryCatch #4 {all -> 0x004e, blocks: (B:9:0x0026, B:95:0x0231, B:92:0x020b, B:100:0x0240, B:12:0x0035, B:68:0x0176, B:63:0x014c, B:65:0x0152, B:71:0x0182, B:72:0x018b, B:74:0x0191, B:76:0x01a3, B:77:0x01a7, B:79:0x01ae, B:80:0x01bb, B:82:0x01c1, B:84:0x01d0, B:85:0x01d4, B:86:0x01e3, B:88:0x01e9, B:90:0x0203, B:70:0x017e, B:15:0x003f, B:51:0x011e, B:53:0x0122, B:57:0x012d, B:60:0x0135, B:62:0x013f, B:78:0x01ac, B:18:0x0049, B:43:0x0104, B:45:0x0108, B:47:0x010e, B:49:0x0114), top: B:110:0x0012 }] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x012d A[Catch: all -> 0x004e, TRY_LEAVE, TryCatch #4 {all -> 0x004e, blocks: (B:9:0x0026, B:95:0x0231, B:92:0x020b, B:100:0x0240, B:12:0x0035, B:68:0x0176, B:63:0x014c, B:65:0x0152, B:71:0x0182, B:72:0x018b, B:74:0x0191, B:76:0x01a3, B:77:0x01a7, B:79:0x01ae, B:80:0x01bb, B:82:0x01c1, B:84:0x01d0, B:85:0x01d4, B:86:0x01e3, B:88:0x01e9, B:90:0x0203, B:70:0x017e, B:15:0x003f, B:51:0x011e, B:53:0x0122, B:57:0x012d, B:60:0x0135, B:62:0x013f, B:78:0x01ac, B:18:0x0049, B:43:0x0104, B:45:0x0108, B:47:0x010e, B:49:0x0114), top: B:110:0x0012 }] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0135 A[Catch: all -> 0x004e, TRY_ENTER, TryCatch #4 {all -> 0x004e, blocks: (B:9:0x0026, B:95:0x0231, B:92:0x020b, B:100:0x0240, B:12:0x0035, B:68:0x0176, B:63:0x014c, B:65:0x0152, B:71:0x0182, B:72:0x018b, B:74:0x0191, B:76:0x01a3, B:77:0x01a7, B:79:0x01ae, B:80:0x01bb, B:82:0x01c1, B:84:0x01d0, B:85:0x01d4, B:86:0x01e3, B:88:0x01e9, B:90:0x0203, B:70:0x017e, B:15:0x003f, B:51:0x011e, B:53:0x0122, B:57:0x012d, B:60:0x0135, B:62:0x013f, B:78:0x01ac, B:18:0x0049, B:43:0x0104, B:45:0x0108, B:47:0x010e, B:49:0x0114), top: B:110:0x0012 }] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0152 A[Catch: all -> 0x004e, TryCatch #4 {all -> 0x004e, blocks: (B:9:0x0026, B:95:0x0231, B:92:0x020b, B:100:0x0240, B:12:0x0035, B:68:0x0176, B:63:0x014c, B:65:0x0152, B:71:0x0182, B:72:0x018b, B:74:0x0191, B:76:0x01a3, B:77:0x01a7, B:79:0x01ae, B:80:0x01bb, B:82:0x01c1, B:84:0x01d0, B:85:0x01d4, B:86:0x01e3, B:88:0x01e9, B:90:0x0203, B:70:0x017e, B:15:0x003f, B:51:0x011e, B:53:0x0122, B:57:0x012d, B:60:0x0135, B:62:0x013f, B:78:0x01ac, B:18:0x0049, B:43:0x0104, B:45:0x0108, B:47:0x010e, B:49:0x0114), top: B:110:0x0012 }] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x017e A[Catch: all -> 0x004e, TryCatch #4 {all -> 0x004e, blocks: (B:9:0x0026, B:95:0x0231, B:92:0x020b, B:100:0x0240, B:12:0x0035, B:68:0x0176, B:63:0x014c, B:65:0x0152, B:71:0x0182, B:72:0x018b, B:74:0x0191, B:76:0x01a3, B:77:0x01a7, B:79:0x01ae, B:80:0x01bb, B:82:0x01c1, B:84:0x01d0, B:85:0x01d4, B:86:0x01e3, B:88:0x01e9, B:90:0x0203, B:70:0x017e, B:15:0x003f, B:51:0x011e, B:53:0x0122, B:57:0x012d, B:60:0x0135, B:62:0x013f, B:78:0x01ac, B:18:0x0049, B:43:0x0104, B:45:0x0108, B:47:0x010e, B:49:0x0114), top: B:110:0x0012 }] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0182 A[Catch: all -> 0x004e, TryCatch #4 {all -> 0x004e, blocks: (B:9:0x0026, B:95:0x0231, B:92:0x020b, B:100:0x0240, B:12:0x0035, B:68:0x0176, B:63:0x014c, B:65:0x0152, B:71:0x0182, B:72:0x018b, B:74:0x0191, B:76:0x01a3, B:77:0x01a7, B:79:0x01ae, B:80:0x01bb, B:82:0x01c1, B:84:0x01d0, B:85:0x01d4, B:86:0x01e3, B:88:0x01e9, B:90:0x0203, B:70:0x017e, B:15:0x003f, B:51:0x011e, B:53:0x0122, B:57:0x012d, B:60:0x0135, B:62:0x013f, B:78:0x01ac, B:18:0x0049, B:43:0x0104, B:45:0x0108, B:47:0x010e, B:49:0x0114), top: B:110:0x0012 }] */
    /* JADX WARN: Removed duplicated region for block: B:82:0x01c1 A[Catch: all -> 0x004e, TryCatch #4 {all -> 0x004e, blocks: (B:9:0x0026, B:95:0x0231, B:92:0x020b, B:100:0x0240, B:12:0x0035, B:68:0x0176, B:63:0x014c, B:65:0x0152, B:71:0x0182, B:72:0x018b, B:74:0x0191, B:76:0x01a3, B:77:0x01a7, B:79:0x01ae, B:80:0x01bb, B:82:0x01c1, B:84:0x01d0, B:85:0x01d4, B:86:0x01e3, B:88:0x01e9, B:90:0x0203, B:70:0x017e, B:15:0x003f, B:51:0x011e, B:53:0x0122, B:57:0x012d, B:60:0x0135, B:62:0x013f, B:78:0x01ac, B:18:0x0049, B:43:0x0104, B:45:0x0108, B:47:0x010e, B:49:0x0114), top: B:110:0x0012 }] */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01e9 A[Catch: all -> 0x004e, LOOP:2: B:86:0x01e3->B:88:0x01e9, LOOP_END, TRY_LEAVE, TryCatch #4 {all -> 0x004e, blocks: (B:9:0x0026, B:95:0x0231, B:92:0x020b, B:100:0x0240, B:12:0x0035, B:68:0x0176, B:63:0x014c, B:65:0x0152, B:71:0x0182, B:72:0x018b, B:74:0x0191, B:76:0x01a3, B:77:0x01a7, B:79:0x01ae, B:80:0x01bb, B:82:0x01c1, B:84:0x01d0, B:85:0x01d4, B:86:0x01e3, B:88:0x01e9, B:90:0x0203, B:70:0x017e, B:15:0x003f, B:51:0x011e, B:53:0x0122, B:57:0x012d, B:60:0x0135, B:62:0x013f, B:78:0x01ac, B:18:0x0049, B:43:0x0104, B:45:0x0108, B:47:0x010e, B:49:0x0114), top: B:110:0x0012 }] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x020b A[Catch: all -> 0x004e, Exception -> 0x023f, TryCatch #0 {Exception -> 0x023f, blocks: (B:9:0x0026, B:95:0x0231, B:92:0x020b, B:90:0x0203), top: B:110:0x0012 }] */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r0v7, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r2v25, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v14, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v15, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v12, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r4v17 */
    /* JADX WARN: Type inference failed for: r4v18, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v19 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v28 */
    /* JADX WARN: Type inference failed for: r4v29 */
    /* JADX WARN: Type inference failed for: r4v3, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r4v30 */
    /* JADX WARN: Type inference failed for: r4v31 */
    /* JADX WARN: Type inference failed for: r4v4, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r4v41 */
    /* JADX WARN: Type inference failed for: r4v42 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:66:0x0172 -> B:68:0x0176). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:93:0x022e -> B:95:0x0231). Please report as a decompilation issue!!! */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        ?? r4;
        boolean zA;
        Object obj2;
        ?? r0;
        aoer aoerVar;
        Object obj3;
        Set setAv;
        Iterator it;
        ArrayList arrayList;
        Object obj4;
        Closeable closeable;
        Iterator it2;
        int size;
        ArrayList arrayList2;
        int i;
        Closeable closeable2;
        fcyl fcylVar = fcyl.a;
        int i2 = this.a;
        ?? r42 = "BugleContacts";
        boolean z = true;
        try {
            if (i2 == 0) {
                fctl.b(obj);
                obj = eiiy.h("GroupNameUiAdapterImpl.getIsGroupRcsCapable");
                try {
                    ctsy ctsyVar = this.b;
                    if (!ctsyVar.d.b || ctsyVar.e == null) {
                        ekrw ekrwVarH = ctsy.a.h();
                        ekrwVarH.X(eksq.a, "BugleContacts");
                        ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/startchat/groupname/GroupNameUiAdapterImpl$getIsGroupRcsCapable$$inlined$withLegacyPropagatingContext$1", "invokeSuspend", 491, "GroupNameUiAdapterImpl.kt")).q("GroupNameUiAdapterImpl#getIsGroupRcsCapable: check from recipientCache");
                        if (ctsyVar.o.a()) {
                            this.j = obj;
                            this.a = 2;
                            Object objC = ((cuec) ctsyVar.n.b()).a().c();
                            if (objC != fcylVar) {
                                obj2 = obj;
                                obj = objC;
                                aoerVar = (aoer) obj;
                                obj3 = obj2;
                                if (aoerVar != null) {
                                }
                                zA = false;
                                r4 = obj3;
                                if (zA) {
                                }
                            }
                        } else {
                            r4 = obj;
                            zA = true;
                            if (zA) {
                            }
                        }
                    } else {
                        ctsy ctsyVar2 = this.b;
                        ConversationId conversationId = ctsyVar2.e;
                        conversationId.getClass();
                        this.j = obj;
                        this.a = 1;
                        eiju eijuVarB = ((DefaultConversation) ((ajvr) ctsyVar2.l.b()).L((BugleConversationId) conversationId, false)).f.b();
                        eijuVarB.getClass();
                        Object objC2 = fdxs.c(eijuVarB, this);
                        if (objC2 != fcylVar) {
                            r0 = obj;
                            obj = objC2;
                            boolean zD = bvdi.d(((ajts) obj).A());
                            ekrw ekrwVarH2 = ctsy.a.h();
                            ekrwVarH2.X(eksq.a, "BugleContacts");
                            ekrd ekrdVar = (ekrd) ekrwVarH2.h("com/google/android/apps/messaging/startchat/groupname/GroupNameUiAdapterImpl$getIsGroupRcsCapable$$inlined$withLegacyPropagatingContext$1", "invokeSuspend", 483, "GroupNameUiAdapterImpl.kt");
                            Boolean boolValueOf = Boolean.valueOf(zD);
                            ekrdVar.t("GroupNameUiAdapterImpl#getIsGroupRcsCapable: isRcsGroup in rename mode: %s", boolValueOf);
                            fczl.a(r0, null);
                            return boolValueOf;
                        }
                    }
                    return fcylVar;
                } catch (Throwable th) {
                    r42 = obj;
                    th = th;
                    throw th;
                }
            }
            if (i2 == 1) {
                r0 = (Closeable) this.j;
                try {
                    fctl.b(obj);
                    r0 = r0;
                    boolean zD2 = bvdi.d(((ajts) obj).A());
                    ekrw ekrwVarH22 = ctsy.a.h();
                    ekrwVarH22.X(eksq.a, "BugleContacts");
                    ekrd ekrdVar2 = (ekrd) ekrwVarH22.h("com/google/android/apps/messaging/startchat/groupname/GroupNameUiAdapterImpl$getIsGroupRcsCapable$$inlined$withLegacyPropagatingContext$1", "invokeSuspend", 483, "GroupNameUiAdapterImpl.kt");
                    Boolean boolValueOf2 = Boolean.valueOf(zD2);
                    ekrdVar2.t("GroupNameUiAdapterImpl#getIsGroupRcsCapable: isRcsGroup in rename mode: %s", boolValueOf2);
                    fczl.a(r0, null);
                    return boolValueOf2;
                } catch (Throwable th2) {
                    th = th2;
                    r42 = r0;
                    try {
                        throw th;
                    } catch (Throwable th3) {
                        fczl.a(r42, th);
                        throw th3;
                    }
                }
            }
            if (i2 == 2) {
                Closeable closeable3 = (Closeable) this.j;
                fctl.b(obj);
                obj2 = closeable3;
                aoerVar = (aoer) obj;
                obj3 = obj2;
                if (aoerVar != null) {
                    anpj anpjVarF = aoerVar.f();
                    obj3 = obj2;
                    if (anpjVarF != null) {
                        eiju eijuVarB2 = anpjVarF.b();
                        obj3 = obj2;
                        if (eijuVarB2 != null) {
                            this.j = obj2;
                            this.a = 3;
                            obj = fdxs.c(eijuVarB2, this);
                            obj4 = obj2;
                        }
                    }
                }
                zA = false;
                r4 = obj3;
                if (zA) {
                }
            } else if (i2 == 3) {
                Closeable closeable4 = (Closeable) this.j;
                fctl.b(obj);
                obj4 = closeable4;
                aoio aoioVar = (aoio) obj;
                obj3 = obj4;
                if (aoioVar != null) {
                    zA = aoioVar.a();
                    r4 = obj4;
                } else {
                    zA = false;
                    r4 = obj3;
                }
                if (zA) {
                    fczl.a(r4, null);
                    return false;
                }
                if (!this.b.t.a()) {
                    setAv = fcvq.a;
                    closeable = r4;
                    List list = this.i.a;
                    ArrayList arrayList3 = new ArrayList();
                    while (r1.hasNext()) {
                    }
                    ArrayList arrayList4 = new ArrayList(fcva.p(arrayList3, 10));
                    it2 = arrayList3.iterator();
                    while (it2.hasNext()) {
                    }
                    size = arrayList4.size();
                    arrayList2 = arrayList4;
                    i = 0;
                    r42 = closeable;
                    if (i < size) {
                    }
                    Boolean boolValueOf3 = Boolean.valueOf(z);
                    fczl.a(r42, null);
                    return boolValueOf3;
                }
                List list2 = this.c;
                ArrayList arrayList5 = new ArrayList();
                it = list2.iterator();
                arrayList = arrayList5;
                closeable2 = r4;
                if (it.hasNext()) {
                }
            } else {
                if (i2 != 4) {
                    size = this.h;
                    i = this.g;
                    ?? r3 = this.d;
                    Closeable closeable5 = (Closeable) this.j;
                    fctl.b(obj);
                    ArrayList arrayList6 = r3;
                    r42 = closeable5;
                    obj.getClass();
                    if (((Boolean) obj).booleanValue()) {
                        i++;
                        arrayList2 = arrayList6;
                        r42 = r42;
                        if (i < size) {
                            fdkf fdkfVarE = auvw.e(((ctxe) arrayList2.get(i)).a.K());
                            this.j = r42;
                            this.d = arrayList2;
                            this.e = null;
                            this.f = null;
                            this.g = i;
                            this.h = size;
                            this.a = 5;
                            obj = fdkfVarE.c(this);
                            arrayList6 = arrayList2;
                            r42 = r42;
                        }
                        Boolean boolValueOf32 = Boolean.valueOf(z);
                        fczl.a(r42, null);
                        return boolValueOf32;
                    }
                    z = false;
                    Boolean boolValueOf322 = Boolean.valueOf(z);
                    fczl.a(r42, null);
                    return boolValueOf322;
                }
                Object next = this.f;
                ?? r2 = this.e;
                ?? r32 = this.d;
                Closeable closeable6 = (Closeable) this.j;
                fctl.b(obj);
                Iterator it3 = r2;
                ArrayList arrayList7 = r32;
                Closeable closeable7 = closeable6;
                it = it3;
                arrayList = arrayList7;
                closeable2 = closeable7;
                if (((aoio) obj).a()) {
                    arrayList7.add(next);
                    it = it3;
                    arrayList = arrayList7;
                    closeable2 = closeable7;
                }
                if (it.hasNext()) {
                    next = it.next();
                    eiju eijuVarB3 = ((aoer) next).f().b();
                    eijuVarB3.getClass();
                    this.j = closeable2;
                    this.d = arrayList;
                    this.e = it;
                    this.f = next;
                    this.a = 4;
                    obj = fdxs.c(eijuVarB3, this);
                    it3 = it;
                    arrayList7 = arrayList;
                    closeable7 = closeable2;
                    if (obj == fcylVar) {
                        return fcylVar;
                    }
                    it = it3;
                    arrayList = arrayList7;
                    closeable2 = closeable7;
                    if (((aoio) obj).a()) {
                    }
                    if (it.hasNext()) {
                        ArrayList arrayList8 = new ArrayList();
                        Iterator it4 = arrayList.iterator();
                        while (it4.hasNext()) {
                            alqm alqmVar = (alqm) fdct.b(((aoer) it4.next()).o());
                            if (alqmVar != null) {
                                arrayList8.add(alqmVar);
                            }
                        }
                        setAv = fcva.av(arrayList8);
                        closeable = closeable2;
                        List list3 = this.i.a;
                        ArrayList arrayList32 = new ArrayList();
                        for (Object obj5 : list3) {
                            if (!setAv.contains(((ChipData) obj5).a)) {
                                arrayList32.add(obj5);
                            }
                        }
                        ArrayList arrayList42 = new ArrayList(fcva.p(arrayList32, 10));
                        it2 = arrayList32.iterator();
                        while (it2.hasNext()) {
                            arrayList42.add(((ctxu) this.b.j.b()).b(((ChipData) it2.next()).a));
                        }
                        size = arrayList42.size();
                        arrayList2 = arrayList42;
                        i = 0;
                        r42 = closeable;
                        if (i < size) {
                        }
                        Boolean boolValueOf3222 = Boolean.valueOf(z);
                        fczl.a(r42, null);
                        return boolValueOf3222;
                    }
                }
            }
        } catch (Throwable th4) {
            th = th4;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        ctrv ctrvVar = new ctrv(fcxyVar, this.b, this.c, this.i);
        ctrvVar.j = obj;
        return ctrvVar;
    }
}
