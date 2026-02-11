package defpackage;

import android.content.Context;
import android.content.res.Resources;
import com.google.android.apps.messaging.R;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class ctmv implements ctmq {
    public static final fdae a = new fdae() { // from class: ctmr
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // defpackage.fdae
        public final Object invoke() {
            return fctx.a;
        }
    };
    public final Context b;
    public final ctjm c;
    public final udn d;
    public final fcsu e;
    public final asgz f;
    public final ardr g;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ctmv(Context context, ctjm ctjmVar, udn udnVar, fcsu fcsuVar, asgz asgzVar, ardr ardrVar) {
        context.getClass();
        ctjmVar.getClass();
        fcsuVar.getClass();
        ardrVar.getClass();
        this.b = context;
        this.c = ctjmVar;
        this.d = udnVar;
        this.e = fcsuVar;
        this.f = asgzVar;
        this.g = ardrVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ctmq
    public final ctmp a(final ctnv ctnvVar, final cudx cudxVar, final fdap fdapVar) {
        ctnvVar.getClass();
        cudxVar.getClass();
        return new ctnb(ctnvVar.a.c().toString(), new fdae() { // from class: ctms
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            /* JADX DEBUG: Multi-variable search result rejected for r1v7, resolved type: E */
            /* JADX DEBUG: Multi-variable search result rejected for r2v22, resolved type: udn */
            /* JADX DEBUG: Multi-variable search result rejected for r4v13, resolved type: E */
            /* JADX DEBUG: Multi-variable search result rejected for r4v5, resolved type: E */
            /* JADX DEBUG: Multi-variable search result rejected for r7v8, resolved type: E */
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:60:0x0197  */
            /* JADX WARN: Removed duplicated region for block: B:66:0x01b0  */
            /* JADX WARN: Removed duplicated region for block: B:69:0x01b5  */
            /* JADX WARN: Removed duplicated region for block: B:71:0x01cc  */
            /* JADX WARN: Type inference failed for: r8v1 */
            /* JADX WARN: Type inference failed for: r8v2, types: [boolean] */
            /* JADX WARN: Type inference failed for: r8v7 */
            @Override // defpackage.fdae
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object invoke() throws Resources.NotFoundException {
                int size;
                boolean z;
                fdae fdaeVarC;
                String str;
                ?? r8;
                ArrayList arrayList;
                String str2;
                djyu djysVar;
                djyi djyiVar;
                char c;
                String string;
                ctnv ctnvVar2 = ctnvVar;
                ajou ajouVar = ctnvVar2.a;
                String strD = ajouVar.d();
                ekgb ekgbVarB = ajouVar.b();
                String string2 = ajouVar.c().toString();
                ctmv ctmvVar = this;
                ardr ardrVar = ctmvVar.g;
                cudx cudxVar2 = cudxVar;
                boolean zA = cudxVar2.a(ajouVar);
                if (ardrVar.a()) {
                    HashSet hashSet = new HashSet();
                    ArrayList arrayList2 = new ArrayList();
                    ekqh it = ekgbVarB.iterator();
                    while (it.hasNext()) {
                        E next = it.next();
                        if (hashSet.add(((ajpk) next).a)) {
                            arrayList2.add(next);
                        }
                    }
                    size = arrayList2.size();
                } else {
                    size = 0;
                }
                int i = ctnvVar2.b;
                boolean z2 = size > 1;
                if (z2) {
                    fdaeVarC = ctmv.a;
                    z = false;
                } else {
                    z = false;
                    fdaeVarC = ctmvVar.c.c(ajouVar, i, cudxVar2.d, false, null);
                }
                fdae fdaeVar = fdaeVarC;
                fdap fdapVar2 = fdapVar;
                String string3 = null;
                if (z2) {
                    ekgb ekgbVarB2 = ajouVar.b();
                    HashSet hashSet2 = new HashSet();
                    ArrayList arrayList3 = new ArrayList();
                    ekqh it2 = ekgbVarB2.iterator();
                    while (it2.hasNext()) {
                        E next2 = it2.next();
                        if (hashSet2.add(((ajpk) next2).a)) {
                            arrayList3.add(next2);
                        }
                    }
                    if (arrayList3.size() <= 1) {
                        throw new IllegalArgumentException("contact entry has a single distinct destination");
                    }
                    List listAl = fcva.al(arrayList3, new ctmt(fdapVar2));
                    arrayList = new ArrayList(fcva.p(listAl, 10));
                    Iterator it3 = listAl.iterator();
                    while (it3.hasNext()) {
                        ajpk ajpkVar = (ajpk) it3.next();
                        ajpkVar.getClass();
                        Iterator it4 = it3;
                        boolean zF = fdbq.f(fdapVar2.invoke(ajpkVar), true);
                        String strA = ctmvVar.d.a(fcva.b(ajpkVar), true);
                        String strA2 = ajpkVar.a();
                        strA2.getClass();
                        if (zF) {
                            c = 853;
                            string = ctmvVar.b.getString(R.string.contact_list_item_rich_tertiary_text);
                        } else {
                            c = 853;
                            string = null;
                        }
                        arrayList.add(new djyn(strA, strA2, string, zF, ctmvVar.c.c(ajouVar, i, cudxVar2.d, false, ajpkVar)));
                        fdapVar2 = fdapVar2;
                        it3 = it4;
                        size = size;
                        strD = strD;
                    }
                    str = strD;
                    r8 = 0;
                } else {
                    str = strD;
                    r8 = z;
                    arrayList = null;
                }
                int i2 = size;
                fdap fdapVar3 = fdapVar2;
                String strA3 = ardrVar.a() ? ctmvVar.d.a(fcva.al(ekgbVarB, new ctmu(fdapVar3)), r8) : ctmvVar.d.a(ekgbVarB, true);
                if (!ardrVar.a()) {
                    str2 = string2;
                    String str3 = str;
                    djysVar = cudxVar2.d.e() ? new djys(((uds) ctmvVar.e.b()).b(ajouVar, false), str3, strA3, zA, fcva.b(ctmvVar.b(strA3, ((ekoe) ekgbVarB).c)), fdaeVar, new djyo(ctmvVar.f.a())) : new djyl(((uds) ctmvVar.e.b()).b(ajouVar, false), str3, strA3, fcva.b(ctmvVar.b(strA3, ((ekoe) ekgbVarB).c)), fdaeVar, new djyo(ctmvVar.f.a()), 8);
                } else if (!ekgbVarB.isEmpty()) {
                    ekqh it5 = ekgbVarB.iterator();
                    while (it5.hasNext()) {
                        if (fdbq.f(fdapVar3.invoke((ajpk) it5.next()), true)) {
                            djyiVar = djyi.b;
                            break;
                        }
                    }
                    if (ekgbVarB.isEmpty()) {
                    }
                } else if (ekgbVarB.isEmpty()) {
                    ekqh it6 = ekgbVarB.iterator();
                    while (it6.hasNext()) {
                        if (fdapVar3.invoke((ajpk) it6.next()) == null) {
                            djyiVar = djyi.c;
                            break;
                        }
                    }
                    djyiVar = djyi.a;
                    djyi djyiVar2 = djyiVar;
                    if (!z2) {
                    }
                    str2 = string2;
                    djysVar = new djym(((uds) ctmvVar.e.b()).b(ajouVar, false), str, strA3, string3, arrayList, zA, fcva.b(ctmvVar.b(strA3, ((ekoe) ekgbVarB).c)), djyiVar2, fdaeVar, new djyo(ctmvVar.f.a()));
                } else {
                    djyiVar = djyi.a;
                    djyi djyiVar22 = djyiVar;
                    if (!z2) {
                        Context context = ctmvVar.b;
                        Object[] objArr = new Object[1];
                        objArr[r8] = Integer.valueOf(i2 - 1);
                        string3 = context.getString(R.string.multiple_destinations_tertiary_text, objArr);
                    } else if (djyiVar22 == djyi.b) {
                        string3 = ctmvVar.b.getString(R.string.contact_list_item_rich_tertiary_text);
                    }
                    str2 = string2;
                    djysVar = new djym(((uds) ctmvVar.e.b()).b(ajouVar, false), str, strA3, string3, arrayList, zA, fcva.b(ctmvVar.b(strA3, ((ekoe) ekgbVarB).c)), djyiVar22, fdaeVar, new djyo(ctmvVar.f.a()));
                }
                return new ctmw(str2, djysVar, ajouVar.e());
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final djwf b(String str, int i) {
        if (!this.g.a() && i > 1) {
            str = fdgn.U(str);
        }
        return new djwf(3, 2, 0, str.length());
    }
}
