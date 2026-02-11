package defpackage;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.provider.ContactsContract;
import android.text.TextUtils;
import com.google.android.apps.messaging.R;
import java.util.ArrayList;
import java.util.Collections;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class bacr {
    private static final cqce o = cqce.g("BugleDataModel", "ContactListItemData");
    public long a;
    public long b;
    public String c;
    public long d;
    public String e;
    public String f;
    public Uri g;
    public ArrayList h;
    public qxf i;
    public CharSequence j;
    public boolean k;
    public boolean l;
    public boolean m;
    public final bacp n;
    private final Context p;
    private final cmvy q;
    private final cqiz r;
    private final cssf s;
    private final axjf t;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public bacr(Context context, bacp bacpVar, cmvy cmvyVar, cqiz cqizVar, cssf cssfVar, axjf axjfVar) {
        this.p = context;
        this.n = bacpVar;
        this.q = cmvyVar;
        this.r = cqizVar;
        this.s = cssfVar;
        this.t = axjfVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static boolean g(String str) {
        return TextUtils.isEmpty(str) || str.trim().length() == 0;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int a() {
        return this.h.size();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final qxf b(bacq bacqVar) {
        alqm alqmVar = bacqVar.a;
        if (TextUtils.isEmpty(alqmVar.p(((Boolean) alrj.a.e()).booleanValue())) || !this.h.contains(bacqVar)) {
            throw new IllegalStateException(String.valueOf(cqcv.b(((alqk) alqmVar).o())).concat(" doesn't belong to this contact"));
        }
        qxf qxfVar = this.i;
        return qxfVar != null ? qxfVar : this.r.l(this.e, alqmVar, bacqVar.b, bacqVar.c, this.b, this.c, -1L, this.a, this.g, this.l);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final bacq c(int i) {
        return (bacq) this.h.get(i);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String d(String str) {
        String string;
        if (!TextUtils.isEmpty(str)) {
            return this.s.d(str);
        }
        String strC = cssf.c(ejwk.b(((bacq) this.h.get(0)).a.F().a));
        return (!cpdz.a(this.b) || (string = this.p.getResources().getString(R.string.contact_list_send_to_text, strC)) == null) ? strC : string;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0133  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void e(Cursor cursor) throws NumberFormatException {
        ArrayList arrayList;
        int i;
        this.a = cursor.getLong(7);
        this.b = cursor.getLong(0);
        this.c = cursor.getString(6);
        this.d = -1L;
        this.f = cursor.getString(9);
        String string = cursor.getString(2);
        this.g = string != null ? Uri.parse(string) : null;
        this.k = false;
        String string2 = cursor.getString(3);
        String string3 = cursor.getString(4);
        String string4 = cursor.getString(5);
        if (g(string2)) {
            o.r("destinationsString is null.");
            arrayList = new ArrayList();
            arrayList.add(this.n.a(this.p.getString(R.string.sim_settings_unknown_number), 12, null));
        } else {
            if (string3 == null) {
                string3 = "7";
            }
            String[] strArrSplit = string2.split("\u001f", -1);
            String[] strArrSplit2 = string3.split("\u001f", -1);
            int length = strArrSplit.length;
            int length2 = strArrSplit2.length;
            if (length != length2) {
                cqaz.c("destination arrays are different lengths");
            }
            int iMin = Math.min(length, length2);
            ArrayList arrayList2 = new ArrayList(iMin);
            if (string4 != null) {
                String[] strArrSplit3 = string4.split("\u001f", -1);
                Collections.addAll(arrayList2, new String[strArrSplit3.length]);
                for (int i2 = 0; i2 < strArrSplit3.length; i2++) {
                    String str = strArrSplit3[i2];
                    if (str != null && !str.equals("\u0000")) {
                        arrayList2.set(i2, str);
                    }
                }
            }
            if (arrayList2.size() < iMin) {
                Collections.addAll(arrayList2, new String[iMin - arrayList2.size()]);
            }
            csq csqVar = new csq(iMin);
            for (int i3 = 0; i3 < iMin; i3++) {
                try {
                    i = Integer.parseInt(strArrSplit2[i3]);
                } catch (NumberFormatException e) {
                    cqbd cqbdVarE = o.e();
                    cqbdVarE.I(strArrSplit2[i3]);
                    cqbdVarE.I("is not a valid destination type.");
                    cqbdVarE.s(e);
                    i = 7;
                }
                String str2 = (String) arrayList2.get(i3);
                if (!g(strArrSplit[i3])) {
                    String strE = this.q.e(strArrSplit[i3]);
                    strArrSplit[i3] = strE;
                    bacq bacqVarA = this.n.a(strE, i, str2);
                    alqm alqmVar = bacqVarA.a;
                    bacq bacqVar = (bacq) csqVar.get(alqmVar);
                    boolean zBooleanValue = ((Boolean) alrj.a.e()).booleanValue();
                    if (bacqVar != null) {
                        if (ejwk.b(alqmVar.p(zBooleanValue)).length() > ejwk.b(bacqVar.a.p(zBooleanValue)).length()) {
                            csqVar.put(alqmVar, bacqVarA);
                        }
                    }
                }
            }
            arrayList = new ArrayList(csqVar.values());
            Collections.sort(arrayList);
        }
        this.h = arrayList;
        String string5 = cursor.getString(1);
        String strD = d(string5);
        this.j = strD;
        if (string5 == null) {
            string5 = strD.toString();
        }
        this.e = string5;
        this.l = true;
        if (!cursor.isFirst() && cursor.moveToPrevious()) {
            if (this.b == cursor.getLong(0)) {
                this.l = false;
            }
            cursor.moveToNext();
        }
        this.i = null;
        if (this.h.size() == 1) {
            this.i = b((bacq) this.h.get(0));
        }
        long j = this.b;
        ekrg ekrgVar = cqiz.a;
        this.m = ContactsContract.Contacts.isEnterpriseContactId(j);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Uri f() {
        return this.t.a(bbbd.r(b((bacq) this.h.get(0))));
    }
}
