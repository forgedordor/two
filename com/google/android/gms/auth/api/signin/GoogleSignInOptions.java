package com.google.android.gms.auth.api.signin;

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.gms.auth.api.signin.internal.GoogleSignInOptionsExtensionParcelable;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.dbre;
import defpackage.dbrf;
import defpackage.dbrg;
import defpackage.dbrt;
import defpackage.dcfa;
import defpackage.dclw;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: PG */
@Deprecated
/* loaded from: classes3.dex */
public class GoogleSignInOptions extends AbstractSafeParcelable implements ReflectedParcelable, dcfa {
    public static final Parcelable.Creator<GoogleSignInOptions> CREATOR;
    public static final Scope a;
    public static final Scope b;
    public static final Scope c;
    public static final Scope d;
    public static final GoogleSignInOptions e;
    public static final Comparator f;
    final int g;
    public final ArrayList h;
    public final Account i;
    public final boolean j;
    public final boolean k;
    public final boolean l;
    public final String m;
    public final String n;
    public final ArrayList o;
    public final String p;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static {
        Scope scope = new Scope("profile");
        a = scope;
        new Scope("email");
        b = new Scope("openid");
        Scope scope2 = new Scope("https://www.googleapis.com/auth/games_lite");
        c = scope2;
        d = new Scope("https://www.googleapis.com/auth/games");
        dbrf dbrfVar = new dbrf();
        dbrfVar.b();
        dbrfVar.a.add(scope);
        e = dbrfVar.a();
        dbrf dbrfVar2 = new dbrf();
        dbrfVar2.c(scope2, new Scope[0]);
        dbrfVar2.a();
        CREATOR = new dbrg();
        f = new dbre();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public GoogleSignInOptions(int i, ArrayList arrayList, Account account, boolean z, boolean z2, boolean z3, String str, String str2, Map map, String str3) {
        this.g = i;
        this.h = arrayList;
        this.i = account;
        this.j = z;
        this.k = z2;
        this.l = z3;
        this.m = str;
        this.n = str2;
        this.o = new ArrayList(map.values());
        this.p = str3;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static Map b(List list) {
        HashMap map = new HashMap();
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                GoogleSignInOptionsExtensionParcelable googleSignInOptionsExtensionParcelable = (GoogleSignInOptionsExtensionParcelable) it.next();
                map.put(Integer.valueOf(googleSignInOptionsExtensionParcelable.b), googleSignInOptionsExtensionParcelable);
            }
        }
        return map;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final ArrayList a() {
        return new ArrayList(this.h);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:24:0x004b A[Catch: ClassCastException -> 0x007b, TryCatch #0 {ClassCastException -> 0x007b, blocks: (B:5:0x0004, B:7:0x000e, B:10:0x0017, B:12:0x0027, B:15:0x0032, B:17:0x0036, B:22:0x0043, B:24:0x004b, B:30:0x005d, B:32:0x0063, B:34:0x0069, B:36:0x006f, B:27:0x0054, B:20:0x003b), top: B:42:0x0004 }] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0054 A[Catch: ClassCastException -> 0x007b, TryCatch #0 {ClassCastException -> 0x007b, blocks: (B:5:0x0004, B:7:0x000e, B:10:0x0017, B:12:0x0027, B:15:0x0032, B:17:0x0036, B:22:0x0043, B:24:0x004b, B:30:0x005d, B:32:0x0063, B:34:0x0069, B:36:0x006f, B:27:0x0054, B:20:0x003b), top: B:42:0x0004 }] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0079 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean equals(Object obj) {
        String str;
        if (obj == null) {
            return false;
        }
        try {
            GoogleSignInOptions googleSignInOptions = (GoogleSignInOptions) obj;
            if (this.o.isEmpty() && googleSignInOptions.o.isEmpty()) {
                ArrayList arrayList = this.h;
                if (arrayList.size() == googleSignInOptions.a().size() && arrayList.containsAll(googleSignInOptions.a())) {
                    Account account = this.i;
                    if (account == null) {
                        if (googleSignInOptions.i == null) {
                            str = this.m;
                            if (TextUtils.isEmpty(str)) {
                                if (str.equals(googleSignInOptions.m)) {
                                    if (this.l == googleSignInOptions.l) {
                                        if (!TextUtils.equals(this.p, googleSignInOptions.p)) {
                                        }
                                    }
                                }
                            } else if (TextUtils.isEmpty(googleSignInOptions.m)) {
                                if (this.l == googleSignInOptions.l && this.j == googleSignInOptions.j && this.k == googleSignInOptions.k) {
                                    if (!TextUtils.equals(this.p, googleSignInOptions.p)) {
                                        return true;
                                    }
                                }
                            }
                        }
                    } else if (account.equals(googleSignInOptions.i)) {
                        str = this.m;
                        if (TextUtils.isEmpty(str)) {
                        }
                    }
                }
            }
        } catch (ClassCastException unused) {
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.h;
        int size = arrayList2.size();
        for (int i = 0; i < size; i++) {
            arrayList.add(((Scope) arrayList2.get(i)).b);
        }
        Collections.sort(arrayList);
        dbrt dbrtVar = new dbrt();
        dbrtVar.b(arrayList);
        dbrtVar.b(this.i);
        dbrtVar.b(this.m);
        dbrtVar.a(this.l);
        dbrtVar.a(this.j);
        dbrtVar.a(this.k);
        dbrtVar.b(this.p);
        return dbrtVar.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = dclw.a(parcel);
        dclw.i(parcel, 1, this.g);
        dclw.n(parcel, 2, a(), false);
        dclw.k(parcel, 3, this.i, i, false);
        dclw.d(parcel, 4, this.j);
        dclw.d(parcel, 5, this.k);
        dclw.d(parcel, 6, this.l);
        dclw.m(parcel, 7, this.m, false);
        dclw.m(parcel, 8, this.n, false);
        dclw.n(parcel, 9, this.o, false);
        dclw.m(parcel, 10, this.p, false);
        dclw.c(parcel, iA);
    }
}
