package defpackage;

import android.content.ContentValues;
import android.net.Uri;
import com.google.android.apps.messaging.shared.datamodel.databasegen.tabledefinitions.ProfilesTable;
import j$.util.Optional;
import j$.util.function.Consumer$CC;
import j$.util.function.Function$CC;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class aogy extends fcyz implements fdat {
    int a;
    final /* synthetic */ aoha b;
    final /* synthetic */ aofc c;
    final /* synthetic */ Optional d;
    Object e;
    Object f;
    private /* synthetic */ Object g;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public aogy(fcxy fcxyVar, aoha aohaVar, aofc aofcVar, Optional optional) {
        super(2, fcxyVar);
        this.b = aohaVar;
        this.c = aofcVar;
        this.d = optional;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((aogy) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Duplicate block (B:23:0x0095) to fix multi-entry loop: BACK_EDGE: B:23:0x0095 -> B:28:0x00fd */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:44:0x00fd */
    /* JADX WARN: Code restructure failed: missing block: B:10:0x003d, code lost:
    
        if (r11 != r0) goto L11;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:18:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0107  */
    /* JADX WARN: Type inference failed for: r1v11, types: [java.util.Collection] */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v14, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4, types: [java.lang.Object, java.util.Iterator] */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x00d8 -> B:27:0x00d9). Please report as a decompilation issue!!! */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        ?? it;
        ?? r1;
        Object obj2;
        Collection collection;
        boolean zBooleanValue;
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        if (i == 0) {
            fctl.b(obj);
            aoha aohaVar = this.b;
            aofc aofcVar = this.c;
            Optional optional = this.d;
            this.a = 1;
            obj = aohaVar.g(aofcVar, optional, this);
        } else if (i == 1) {
            fctl.b(obj);
        } else if (i != 2) {
            Object obj3 = this.f;
            Object obj4 = this.e;
            collection = (Collection) this.g;
            fctl.b(obj);
            r1 = obj3;
            it = obj4;
            ProfilesTable.BindData bindData = (ProfilesTable.BindData) obj;
            String[] strArr = ProfilesTable.a;
            bsur bsurVar = new bsur();
            bsurVar.ap(new dqty("profiles_table._id", 1, Long.valueOf(bindData.m())));
            zBooleanValue = bindData.G(new bsuq(bsurVar));
            r1.add(Boolean.valueOf(zBooleanValue));
            r1 = collection;
            it = it;
            if (it.hasNext()) {
                aohh aohhVar = (aohh) it.next();
                if (this.c instanceof aoeg) {
                    this.g = r1;
                    this.e = it;
                    this.f = r1;
                    this.a = 2;
                    Object objI = aohhVar.i(this);
                    if (objI != fcylVar) {
                        collection = r1;
                        final btzd btzdVar = (btzd) objI;
                        String[] strArr2 = buat.a;
                        buas buasVar = new buas();
                        buasVar.ap(new dqty("self_profiles._id", 1, Long.valueOf(btzdVar.k())));
                        final buar buarVar = new buar(buasVar);
                        final dqsy dqsyVarB = buat.b();
                        zBooleanValue = ((Boolean) dqsyVarB.o(new ejxr() { // from class: btzb
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.ejxr
                            public final Object get() {
                                String[] strArr3 = buat.a;
                                buaq buaqVar = new buaq();
                                final btzd btzdVar2 = btzdVar;
                                axcm axcmVarO = btzdVar2.o();
                                if (axcmVarO == null || axcmVarO.equals(null)) {
                                    buaqVar.a.putNull("my_identity_token");
                                } else {
                                    buaqVar.a.put("my_identity_token", axcn.b(axcmVarO));
                                }
                                String strP = btzdVar2.p();
                                ContentValues contentValues = buaqVar.a;
                                dqru.v(contentValues, "limited_profile_display_name", strP);
                                Uri uriN = btzdVar2.n();
                                if (uriN == null) {
                                    contentValues.putNull("photo_uri");
                                } else {
                                    contentValues.put("photo_uri", uriN.toString());
                                }
                                boolean zR = btzdVar2.r();
                                int iIntValue = buat.c().intValue();
                                int iIntValue2 = buat.c().intValue();
                                if (iIntValue2 < 60400) {
                                    dqru.x("is_self_profile_shareable", iIntValue2);
                                }
                                if (iIntValue >= 60400) {
                                    contentValues.put("is_self_profile_shareable", Boolean.valueOf(zR));
                                }
                                buar buarVar2 = buarVar;
                                contentValues.put("belongs_to_self_gaia", Boolean.valueOf(btzdVar2.q()));
                                contentValues.put("update_timestamp", Long.valueOf(btzdVar2.m()));
                                buaqVar.al();
                                buaqVar.af(buarVar2);
                                buaqVar.an(new dqsb("self_profiles", "-updateOrInsert-update"));
                                if (buaqVar.b().e() != 0) {
                                    return true;
                                }
                                final dqsy dqsyVar = dqsyVarB;
                                return Boolean.valueOf(dqru.b(buat.b(), "self_profiles", btzdVar2, new Function() { // from class: btyz
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // java.util.function.Function
                                    /* renamed from: andThen */
                                    public final /* synthetic */ Function mo536andThen(Function function) {
                                        return Function$CC.$default$andThen(this, function);
                                    }

                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // java.util.function.Function
                                    public final Object apply(Object obj5) {
                                        return Long.valueOf(dqsyVar.O("self_profiles", (dqst) obj5));
                                    }

                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    public final /* synthetic */ Function compose(Function function) {
                                        return Function$CC.$default$compose(this, function);
                                    }
                                }, new Consumer() { // from class: btza
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // java.util.function.Consumer
                                    /* renamed from: accept */
                                    public final void z(Object obj5) {
                                        Long l = (Long) obj5;
                                        if (l.longValue() >= 0) {
                                            btzd btzdVar3 = btzdVar2;
                                            btzdVar3.a = l.longValue();
                                            btzdVar3.fN(0);
                                        }
                                    }

                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    public final /* synthetic */ Consumer andThen(Consumer consumer) {
                                        return Consumer$CC.$default$andThen(this, consumer);
                                    }
                                }) != -1);
                            }
                        })).booleanValue();
                        r1.add(Boolean.valueOf(zBooleanValue));
                        r1 = collection;
                        it = it;
                        if (it.hasNext()) {
                            Iterator it2 = ((List) r1).iterator();
                            if (it2.hasNext()) {
                                Object next = it2.next();
                                while (it2.hasNext()) {
                                    boolean zBooleanValue2 = ((Boolean) it2.next()).booleanValue();
                                    boolean z = false;
                                    if (((Boolean) next).booleanValue() && zBooleanValue2) {
                                        z = true;
                                    }
                                    next = Boolean.valueOf(z);
                                }
                                obj2 = next;
                            } else {
                                obj2 = null;
                            }
                            return Boolean.valueOf(fdbq.f(obj2, true));
                        }
                    }
                } else {
                    this.g = r1;
                    this.e = it;
                    this.f = r1;
                    this.a = 3;
                    obj = aohhVar.h(this);
                    if (obj != fcylVar) {
                        collection = r1;
                        r1 = r1;
                        it = it;
                        ProfilesTable.BindData bindData2 = (ProfilesTable.BindData) obj;
                        String[] strArr3 = ProfilesTable.a;
                        bsur bsurVar2 = new bsur();
                        bsurVar2.ap(new dqty("profiles_table._id", 1, Long.valueOf(bindData2.m())));
                        zBooleanValue = bindData2.G(new bsuq(bsurVar2));
                        r1.add(Boolean.valueOf(zBooleanValue));
                        r1 = collection;
                        it = it;
                        if (it.hasNext()) {
                        }
                    }
                }
                return fcylVar;
            }
        } else {
            r1 = this.f;
            it = this.e;
            collection = (Collection) this.g;
            fctl.b(obj);
            final btzd btzdVar2 = (btzd) obj;
            String[] strArr4 = buat.a;
            buas buasVar2 = new buas();
            buasVar2.ap(new dqty("self_profiles._id", 1, Long.valueOf(btzdVar2.k())));
            final buar buarVar2 = new buar(buasVar2);
            final dqsy dqsyVarB2 = buat.b();
            zBooleanValue = ((Boolean) dqsyVarB2.o(new ejxr() { // from class: btzb
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.ejxr
                public final Object get() {
                    String[] strArr32 = buat.a;
                    buaq buaqVar = new buaq();
                    final btzd btzdVar22 = btzdVar2;
                    axcm axcmVarO = btzdVar22.o();
                    if (axcmVarO == null || axcmVarO.equals(null)) {
                        buaqVar.a.putNull("my_identity_token");
                    } else {
                        buaqVar.a.put("my_identity_token", axcn.b(axcmVarO));
                    }
                    String strP = btzdVar22.p();
                    ContentValues contentValues = buaqVar.a;
                    dqru.v(contentValues, "limited_profile_display_name", strP);
                    Uri uriN = btzdVar22.n();
                    if (uriN == null) {
                        contentValues.putNull("photo_uri");
                    } else {
                        contentValues.put("photo_uri", uriN.toString());
                    }
                    boolean zR = btzdVar22.r();
                    int iIntValue = buat.c().intValue();
                    int iIntValue2 = buat.c().intValue();
                    if (iIntValue2 < 60400) {
                        dqru.x("is_self_profile_shareable", iIntValue2);
                    }
                    if (iIntValue >= 60400) {
                        contentValues.put("is_self_profile_shareable", Boolean.valueOf(zR));
                    }
                    buar buarVar22 = buarVar2;
                    contentValues.put("belongs_to_self_gaia", Boolean.valueOf(btzdVar22.q()));
                    contentValues.put("update_timestamp", Long.valueOf(btzdVar22.m()));
                    buaqVar.al();
                    buaqVar.af(buarVar22);
                    buaqVar.an(new dqsb("self_profiles", "-updateOrInsert-update"));
                    if (buaqVar.b().e() != 0) {
                        return true;
                    }
                    final dqsy dqsyVar = dqsyVarB2;
                    return Boolean.valueOf(dqru.b(buat.b(), "self_profiles", btzdVar22, new Function() { // from class: btyz
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Function
                        /* renamed from: andThen */
                        public final /* synthetic */ Function mo536andThen(Function function) {
                            return Function$CC.$default$andThen(this, function);
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Function
                        public final Object apply(Object obj5) {
                            return Long.valueOf(dqsyVar.O("self_profiles", (dqst) obj5));
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        public final /* synthetic */ Function compose(Function function) {
                            return Function$CC.$default$compose(this, function);
                        }
                    }, new Consumer() { // from class: btza
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Consumer
                        /* renamed from: accept */
                        public final void z(Object obj5) {
                            Long l = (Long) obj5;
                            if (l.longValue() >= 0) {
                                btzd btzdVar3 = btzdVar22;
                                btzdVar3.a = l.longValue();
                                btzdVar3.fN(0);
                            }
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        public final /* synthetic */ Consumer andThen(Consumer consumer) {
                            return Consumer$CC.$default$andThen(this, consumer);
                        }
                    }) != -1);
                }
            })).booleanValue();
            r1.add(Boolean.valueOf(zBooleanValue));
            r1 = collection;
            it = it;
            if (it.hasNext()) {
            }
        }
        Iterable<aofd> iterable = (Iterable) obj;
        ArrayList arrayList = new ArrayList(fcva.p(iterable, 10));
        for (aofd aofdVar : iterable) {
            aofdVar.getClass();
            arrayList.add((aohh) aofdVar);
        }
        ArrayList arrayList2 = new ArrayList(fcva.p(arrayList, 10));
        it = arrayList.iterator();
        r1 = arrayList2;
        if (it.hasNext()) {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        aogy aogyVar = new aogy(fcxyVar, this.b, this.c, this.d);
        aogyVar.g = obj;
        return aogyVar;
    }
}
