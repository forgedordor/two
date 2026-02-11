package defpackage;

import com.google.android.gms.contactkeys.E2eeContactKeyListParcelable;
import com.google.android.gms.contactkeys.E2eeContactKeyParcelable;
import com.google.android.gms.contactkeys.E2eeSelfKeyListParcelable;
import com.google.android.gms.contactkeys.E2eeSelfKeyParcelable;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class bwaj {
    public static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/datamodel/etouffee/identitykeycontactsync/MessagesContactKeyClient");
    public final fcsu b;
    private final fcsu c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public bwaj(fcsu fcsuVar, fcsu fcsuVar2) {
        fcsuVar.getClass();
        fcsuVar2.getClass();
        this.b = fcsuVar;
        this.c = fcsuVar2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r7v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v1, types: [java.lang.Object, java.util.Set] */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x0068 -> B:22:0x006b). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(Set set, Set set2, fcxy fcxyVar) throws Throwable {
        bwac bwacVar;
        ?? r8;
        Iterator it;
        if (fcxyVar instanceof bwac) {
            bwacVar = (bwac) fcxyVar;
            int i = bwacVar.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                bwacVar.e = i - Integer.MIN_VALUE;
            } else {
                bwacVar = new bwac(this, fcxyVar);
            }
        }
        Object obj = bwacVar.c;
        fcyl fcylVar = fcyl.a;
        int i2 = bwacVar.e;
        if (i2 == 0) {
            fctl.b(obj);
            it = set.iterator();
            r8 = set2;
            while (it.hasNext()) {
            }
            return fctx.a;
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ?? r7 = bwacVar.b;
        Object obj2 = bwacVar.a;
        fctl.b(obj);
        Iterator it2 = r7;
        Object obj3 = obj2;
        ((ains) this.c.b()).e("Bugle.Etouffee.ContactKeyApiService.Success.Count", 1);
        it = it2;
        r8 = obj3;
        while (it.hasNext()) {
            bwaa bwaaVar = (bwaa) it.next();
            if (!r8.contains(bwaaVar)) {
                defn defnVarC = ((dcov) this.b.b()).c(bwaaVar.b, bwaaVar.c, bwaaVar.a);
                bwacVar.a = r8;
                bwacVar.b = it;
                bwacVar.e = 1;
                it2 = it;
                obj3 = r8;
                if (auwr.a(defnVarC, bwacVar) == fcylVar) {
                    return fcylVar;
                }
                ((ains) this.c.b()).e("Bugle.Etouffee.ContactKeyApiService.Success.Count", 1);
                it = it2;
                r8 = obj3;
                while (it.hasNext()) {
                }
            }
        }
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r7v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v3, types: [java.lang.Object, java.util.Set] */
    /* JADX WARN: Type inference failed for: r8v9 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x0069 -> B:22:0x006c). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Set set, Set set2, fcxy fcxyVar) throws Throwable {
        bwad bwadVar;
        ?? r8;
        Iterator it;
        if (fcxyVar instanceof bwad) {
            bwadVar = (bwad) fcxyVar;
            int i = bwadVar.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                bwadVar.e = i - Integer.MIN_VALUE;
            } else {
                bwadVar = new bwad(this, fcxyVar);
            }
        }
        Object obj = bwadVar.c;
        fcyl fcylVar = fcyl.a;
        int i2 = bwadVar.e;
        if (i2 == 0) {
            fctl.b(obj);
            Iterator it2 = set2.iterator();
            r8 = set;
            it = it2;
            while (it.hasNext()) {
            }
            return fctx.a;
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ?? r7 = bwadVar.b;
        Object obj2 = bwadVar.a;
        fctl.b(obj);
        Iterator it3 = r7;
        Object obj3 = obj2;
        ((ains) this.c.b()).e("Bugle.Etouffee.ContactKeyApiService.Success.Count", 3);
        it = it3;
        r8 = obj3;
        while (it.hasNext()) {
            bwab bwabVar = (bwab) it.next();
            if (!r8.contains(bwabVar)) {
                defn defnVarD = ((dcov) this.b.b()).d(bwabVar.b, bwabVar.a);
                bwadVar.a = r8;
                bwadVar.b = it;
                bwadVar.e = 1;
                it3 = it;
                obj3 = r8;
                if (auwr.a(defnVarD, bwadVar) == fcylVar) {
                    return fcylVar;
                }
                ((ains) this.c.b()).e("Bugle.Etouffee.ContactKeyApiService.Success.Count", 3);
                it = it3;
                r8 = obj3;
                while (it.hasNext()) {
                }
            }
        }
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(byte[] bArr, String str, String str2, fcxy fcxyVar) throws Throwable {
        bwae bwaeVar;
        if (fcxyVar instanceof bwae) {
            bwaeVar = (bwae) fcxyVar;
            int i = bwaeVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                bwaeVar.c = i - Integer.MIN_VALUE;
            } else {
                bwaeVar = new bwae(this, fcxyVar);
            }
        }
        Object obj = bwaeVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = bwaeVar.c;
        if (i2 == 0) {
            fctl.b(obj);
            defn defnVarE = ((dcov) this.b.b()).e(str, "google_messages_v1", str2, bArr);
            bwaeVar.c = 1;
            if (auwr.a(defnVarE, bwaeVar) == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(obj);
        }
        ((ains) this.c.b()).e("Bugle.Etouffee.ContactKeyApiService.Success.Count", 5);
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(fcxy fcxyVar) throws Throwable {
        bwaf bwafVar;
        if (fcxyVar instanceof bwaf) {
            bwafVar = (bwaf) fcxyVar;
            int i = bwafVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                bwafVar.c = i - Integer.MIN_VALUE;
            } else {
                bwafVar = new bwaf(this, fcxyVar);
            }
        }
        Object objA = bwafVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = bwafVar.c;
        if (i2 == 0) {
            fctl.b(objA);
            defn defnVarB = ((dcov) this.b.b()).b();
            bwafVar.c = 1;
            objA = auwr.a(defnVarB, bwafVar);
            if (objA == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objA);
        }
        fcxe fcxeVar = new fcxe();
        ekgb<E2eeSelfKeyParcelable> ekgbVar = ((E2eeSelfKeyListParcelable) objA).a;
        if (ekgbVar != null) {
            for (E2eeSelfKeyParcelable e2eeSelfKeyParcelable : ekgbVar) {
                byte[] bArr = e2eeSelfKeyParcelable.e;
                bArr.getClass();
                String str = e2eeSelfKeyParcelable.b;
                str.getClass();
                String str2 = e2eeSelfKeyParcelable.a;
                str2.getClass();
                fcxeVar.put(new bwab(str, str2), bArr);
            }
        }
        return fcwa.b(fcxeVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r0v7, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(fcxy fcxyVar) throws Throwable {
        bwag bwagVar;
        LinkedHashMap linkedHashMap;
        if (fcxyVar instanceof bwag) {
            bwagVar = (bwag) fcxyVar;
            int i = bwagVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                bwagVar.d = i - Integer.MIN_VALUE;
            } else {
                bwagVar = new bwag(this, fcxyVar);
            }
        }
        Object obj = bwagVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = bwagVar.d;
        if (i2 == 0) {
            fctl.b(obj);
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            defn defnVarA = ((dcov) this.b.b()).a();
            bwagVar.a = linkedHashMap2;
            bwagVar.d = 1;
            Object objA = auwr.a(defnVarA, bwagVar);
            if (objA == fcylVar) {
                return fcylVar;
            }
            linkedHashMap = linkedHashMap2;
            obj = objA;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Object obj2 = bwagVar.a;
            fctl.b(obj);
            linkedHashMap = obj2;
        }
        ekgb<E2eeContactKeyParcelable> ekgbVar = ((E2eeContactKeyListParcelable) obj).a;
        if (ekgbVar != null) {
            for (E2eeContactKeyParcelable e2eeContactKeyParcelable : ekgbVar) {
                String str = e2eeContactKeyParcelable.c;
                str.getClass();
                String str2 = e2eeContactKeyParcelable.a;
                str2.getClass();
                String str3 = e2eeContactKeyParcelable.b;
                str3.getClass();
                linkedHashMap.put(new bwaa(str, str2, str3), e2eeContactKeyParcelable.f);
            }
        }
        return linkedHashMap;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r10v10 */
    /* JADX WARN: Type inference failed for: r10v3 */
    /* JADX WARN: Type inference failed for: r10v4, types: [java.lang.Object, java.util.Map] */
    /* JADX WARN: Type inference failed for: r9v6, types: [java.lang.Object] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x0081 -> B:22:0x0084). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(Map map, Map map2, fcxy fcxyVar) throws Throwable {
        bwah bwahVar;
        ?? r10;
        Iterator it;
        if (fcxyVar instanceof bwah) {
            bwahVar = (bwah) fcxyVar;
            int i = bwahVar.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                bwahVar.e = i - Integer.MIN_VALUE;
            } else {
                bwahVar = new bwah(this, fcxyVar);
            }
        }
        Object obj = bwahVar.c;
        fcyl fcylVar = fcyl.a;
        int i2 = bwahVar.e;
        if (i2 == 0) {
            fctl.b(obj);
            Iterator it2 = map2.entrySet().iterator();
            r10 = map;
            it = it2;
            while (it.hasNext()) {
            }
            return fctx.a;
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ?? r9 = bwahVar.b;
        Object obj2 = bwahVar.a;
        fctl.b(obj);
        Iterator it3 = r9;
        Object obj3 = obj2;
        ((ains) this.c.b()).e("Bugle.Etouffee.ContactKeyApiService.Success.Count", 2);
        it = it3;
        r10 = obj3;
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            bwaa bwaaVar = (bwaa) entry.getKey();
            byte[] bArr = (byte[]) entry.getValue();
            if (!Arrays.equals(bArr, (byte[]) r10.get(bwaaVar))) {
                defn defnVarE = ((dcov) this.b.b()).e(bwaaVar.b, bwaaVar.c, bwaaVar.a, bArr);
                bwahVar.a = r10;
                bwahVar.b = it;
                bwahVar.e = 1;
                it3 = it;
                obj3 = r10;
                if (auwr.a(defnVarE, bwahVar) == fcylVar) {
                    return fcylVar;
                }
                ((ains) this.c.b()).e("Bugle.Etouffee.ContactKeyApiService.Success.Count", 2);
                it = it3;
                r10 = obj3;
                while (it.hasNext()) {
                }
            }
        }
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r7v7, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v1, types: [java.lang.Object, java.util.Map] */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x007c -> B:22:0x007f). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g(Map map, Map map2, fcxy fcxyVar) throws Throwable {
        bwai bwaiVar;
        ?? r8;
        Iterator it;
        if (fcxyVar instanceof bwai) {
            bwaiVar = (bwai) fcxyVar;
            int i = bwaiVar.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                bwaiVar.e = i - Integer.MIN_VALUE;
            } else {
                bwaiVar = new bwai(this, fcxyVar);
            }
        }
        Object obj = bwaiVar.c;
        fcyl fcylVar = fcyl.a;
        int i2 = bwaiVar.e;
        if (i2 == 0) {
            fctl.b(obj);
            it = map.entrySet().iterator();
            r8 = map2;
            while (it.hasNext()) {
            }
            return fctx.a;
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ?? r7 = bwaiVar.b;
        Object obj2 = bwaiVar.a;
        fctl.b(obj);
        Iterator it2 = r7;
        Object obj3 = obj2;
        ((ains) this.c.b()).e("Bugle.Etouffee.ContactKeyApiService.Success.Count", 4);
        it = it2;
        r8 = obj3;
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            bwab bwabVar = (bwab) entry.getKey();
            byte[] bArr = (byte[]) entry.getValue();
            if (!Arrays.equals(bArr, (byte[]) r8.get(bwabVar))) {
                defn defnVarF = ((dcov) this.b.b()).f(bwabVar.b, bwabVar.a, bArr);
                bwaiVar.a = r8;
                bwaiVar.b = it;
                bwaiVar.e = 1;
                it2 = it;
                obj3 = r8;
                if (auwr.a(defnVarF, bwaiVar) == fcylVar) {
                    return fcylVar;
                }
                ((ains) this.c.b()).e("Bugle.Etouffee.ContactKeyApiService.Success.Count", 4);
                it = it2;
                r8 = obj3;
                while (it.hasNext()) {
                }
            }
        }
        return fctx.a;
    }
}
