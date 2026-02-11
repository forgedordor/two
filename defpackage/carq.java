package defpackage;

import android.content.Context;
import j$.util.DesugarCollections;
import java.util.ArrayList;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class carq implements carl {
    public final cogw a;
    public final carr b;
    public final Context c;
    public final cqpz d;
    public final fdjx e;
    public final fcyh f;
    private final carj g;
    private final aukz h;
    private final appl i;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public carq(cogw cogwVar, carr carrVar, Context context, cqpz cqpzVar, carj carjVar, aukz aukzVar, fdjx fdjxVar, fdjx fdjxVar2, fcyh fcyhVar, appl applVar) {
        cogwVar.getClass();
        carrVar.getClass();
        context.getClass();
        cqpzVar.getClass();
        aukzVar.getClass();
        fdjxVar.getClass();
        fdjxVar2.getClass();
        fcyhVar.getClass();
        this.a = cogwVar;
        this.b = carrVar;
        this.c = context;
        this.d = cqpzVar;
        this.g = carjVar;
        this.h = aukzVar;
        this.e = fdjxVar2;
        this.f = fcyhVar;
        this.i = applVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00bb A[LOOP:0: B:29:0x00b4->B:31:0x00bb, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x017f A[LOOP:3: B:51:0x0179->B:53:0x017f, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x01d2  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0222  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.carl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(cark carkVar, fcxy fcxyVar) throws Throwable {
        carp carpVar;
        String string;
        cark carkVar2;
        carr carrVar;
        String str;
        cqby cqbyVar;
        carj carjVar;
        ArrayList arrayList;
        emdz emdzVarA;
        if (fcxyVar instanceof carp) {
            carpVar = (carp) fcxyVar;
            int i = carpVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                carpVar.c = i - Integer.MIN_VALUE;
            } else {
                carpVar = new carp(this, fcxyVar);
            }
        }
        Object obj = carpVar.a;
        Object obj2 = fcyl.a;
        int i2 = carpVar.c;
        if (i2 == 0) {
            fctl.b(obj);
            long jA = carkVar.a.a();
            carkVar.c = jA;
            carr carrVar2 = this.b;
            carrVar2.a.set(jA);
            string = carkVar.toString();
            if (carrVar2.c == null) {
                carpVar.d = carkVar;
                carpVar.e = string;
                carpVar.f = carrVar2;
                carpVar.c = 1;
                Object objC = c("BugleCmsRestoreTiming", carpVar);
                if (objC == obj2) {
                    return obj2;
                }
                carkVar2 = carkVar;
                carrVar = carrVar2;
                obj = objC;
                str = string;
            }
            cqbyVar = this.b.c;
            if (cqbyVar != null) {
                cqbyVar.b(4, "BugleCmsRestoreTiming", string);
            }
            if (!((eoth) ((aoth) this.i).a.b()).a("bugle.log_restore_page_timing_stats_to_clearcut") || carkVar.c - carkVar.b > ((Number) cpyl.P.e()).longValue()) {
                carjVar = this.g;
                carkVar.getClass();
                ArrayList<carh> arrayList2 = new ArrayList();
                arrayList = new ArrayList();
                for (String str2 : carkVar.k) {
                    int length = ((String) fdgn.S(str2, new String[]{" "}, 0, 6).get(0)).length();
                    String strSubstring = str2.substring(length + 1);
                    strSubstring.getClass();
                    arrayList.add(new cari(length, strSubstring));
                }
                if (!arrayList.isEmpty()) {
                    arrayList2.add(carj.a(((cari) arrayList.get(0)).b));
                    int i3 = ((cari) arrayList.get(0)).a;
                    String string2 = ((cari) arrayList.get(0)).b;
                    fcuq fcuqVar = new fcuq();
                    int size = arrayList.size();
                    int i4 = 1;
                    while (i4 < size) {
                        cari cariVar = (cari) arrayList.get(i4);
                        int i5 = cariVar.a;
                        if (i5 > i3) {
                            fcuqVar.add(string2);
                        }
                        while (i5 < i3) {
                            fcuqVar.removeLast();
                            i3--;
                        }
                        String str3 = "";
                        String str4 = !fcuqVar.isEmpty() ? (String) fcuqVar.e() : "";
                        String str5 = cariVar.b;
                        int length2 = str4.length();
                        carh carhVarA = carj.a(str5);
                        String str6 = carhVarA.a;
                        StringBuilder sb = new StringBuilder();
                        sb.append(str4);
                        if (length2 > 0) {
                            str3 = "__";
                        }
                        sb.append(str3);
                        sb.append(str6);
                        string2 = sb.toString();
                        arrayList2.add(new carh(string2, carhVarA.b));
                        i4++;
                        i3 = i5;
                    }
                }
                ArrayList arrayList3 = new ArrayList();
                for (carh carhVar : arrayList2) {
                    emef emefVar = (emef) emeg.a.createBuilder();
                    emefVar.getClass();
                    String str7 = carhVar.a;
                    emefVar.copyOnWrite();
                    emeg emegVar = (emeg) emefVar.instance;
                    emegVar.b |= 1;
                    emegVar.c = str7;
                    int i6 = carhVar.b;
                    emefVar.copyOnWrite();
                    emeg emegVar2 = (emeg) emefVar.instance;
                    emegVar2.b |= 2;
                    emegVar2.d = i6;
                    evsn evsnVarBuild = emefVar.build();
                    evsnVarBuild.getClass();
                    arrayList3.add((emeg) evsnVarBuild);
                }
                if (((eoth) ((aosz) carjVar.a).a.b()).a("bugle.log_fgs_and_filtered_length_to_timing_stats")) {
                    emdy emdyVar = (emdy) emdz.a.createBuilder();
                    emdyVar.getClass();
                    emlz.b(carkVar.d, emdyVar);
                    emlz.e(carkVar.e, emdyVar);
                    emlz.c(carkVar.i, emdyVar);
                    emlz.d((int) (carkVar.c - carkVar.b), emdyVar);
                    DesugarCollections.unmodifiableList(((emdz) emdyVar.instance).g).getClass();
                    emlz.f(arrayList3, emdyVar);
                    emdzVarA = emlz.a(emdyVar);
                } else {
                    emdy emdyVar2 = (emdy) emdz.a.createBuilder();
                    emdyVar2.getClass();
                    emlz.b(carkVar.d, emdyVar2);
                    emlz.e(carkVar.e, emdyVar2);
                    emlz.c(carkVar.i, emdyVar2);
                    emlz.d((int) (carkVar.c - carkVar.b), emdyVar2);
                    int i7 = carkVar.h;
                    emdyVar2.copyOnWrite();
                    emdz emdzVar = (emdz) emdyVar2.instance;
                    emdzVar.b |= 32;
                    emdzVar.i = i7;
                    boolean z = carkVar.j;
                    emdyVar2.copyOnWrite();
                    emdz emdzVar2 = (emdz) emdyVar2.instance;
                    emdzVar2.b |= 16;
                    emdzVar2.h = z;
                    DesugarCollections.unmodifiableList(((emdz) emdyVar2.instance).g).getClass();
                    emlz.f(arrayList3, emdyVar2);
                    emdzVarA = emlz.a(emdyVar2);
                }
                aukz aukzVar = this.h;
                emce emceVar = (emce) emek.a.createBuilder();
                emceVar.copyOnWrite();
                emek emekVar = (emek) emceVar.instance;
                emekVar.o = emdzVarA;
                emekVar.b |= 32768;
                aukzVar.r((emek) emceVar.build());
            }
            return fctx.a;
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        carrVar = carpVar.f;
        str = carpVar.e;
        carkVar2 = carpVar.d;
        fctl.b(obj);
        carrVar.c = (cqby) obj;
        carkVar = carkVar2;
        string = str;
        cqbyVar = this.b.c;
        if (cqbyVar != null) {
        }
        if (!((eoth) ((aoth) this.i).a.b()).a("bugle.log_restore_page_timing_stats_to_clearcut")) {
            carjVar = this.g;
            carkVar.getClass();
            ArrayList<carh> arrayList22 = new ArrayList();
            arrayList = new ArrayList();
            while (r2.hasNext()) {
            }
            if (!arrayList.isEmpty()) {
            }
            ArrayList arrayList32 = new ArrayList();
            while (r0.hasNext()) {
            }
            if (((eoth) ((aosz) carjVar.a).a.b()).a("bugle.log_fgs_and_filtered_length_to_timing_stats")) {
            }
            aukz aukzVar2 = this.h;
            emce emceVar2 = (emce) emek.a.createBuilder();
            emceVar2.copyOnWrite();
            emek emekVar2 = (emek) emceVar2.instance;
            emekVar2.o = emdzVarA;
            emekVar2.b |= 32768;
            aukzVar2.r((emek) emceVar2.build());
        }
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.carl
    public final void b(String str) {
        cqby cqbyVar = this.b.c;
        if (cqbyVar != null) {
            cqbyVar.b(4, "BugleCmsRestoreTiming", str);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Object c(String str, fcxy fcxyVar) {
        return fdin.a(eicg.a(this.f), new carm(null, this, str), fcxyVar);
    }
}
