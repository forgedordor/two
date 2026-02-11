package defpackage;

import android.accounts.Account;
import android.content.Context;
import com.google.common.util.concurrent.ListenableFuture;
import java.io.BufferedInputStream;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Map;
import java.util.NoSuchElementException;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class edwi implements edvz {
    public static final ekrg a = ekrg.c("com/google/android/libraries/user/profile/quickeditor/data/ProfileRepositoryImpl");
    public final edvw b;
    public final etul c;
    public final fcyh d;
    public final fduf e;
    public final fdvc f;
    public final ecxn g;
    public final ecxv h;
    public final edvr i;
    public final edvo j;
    private final eyde k;
    private final esyd l;
    private final ecxu m;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public edwi(edvw edvwVar, eyde eydeVar, ecxn ecxnVar, ecxu ecxuVar, ecxv ecxvVar, etul etulVar, fcyh fcyhVar, fcyh fcyhVar2, edvr edvrVar, edvo edvoVar) {
        fcyhVar.getClass();
        fcyhVar2.getClass();
        this.b = edvwVar;
        this.k = eydeVar;
        this.g = ecxnVar;
        this.m = ecxuVar;
        this.h = ecxvVar;
        this.c = etulVar;
        this.d = fcyhVar;
        this.i = edvrVar;
        this.j = edvoVar;
        fduf fdufVarA = fdvf.a(edwo.a);
        this.e = fdufVarA;
        this.f = fdufVarA;
        this.l = new esyd();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.edvz
    public final Object a() {
        fduf fdufVar = this.e;
        edwq edwqVar = (edwq) fdufVar.c();
        if (edwqVar instanceof edwl) {
            edwl edwlVar = (edwl) edwqVar;
            fdufVar.f(new edwn(edwlVar.d, edwlVar.e, edwlVar.c, edwlVar.f, edwlVar.g, edwlVar.h, edwlVar.i, true));
        }
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r6v4, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(fdlr fdlrVar, fdap fdapVar, fcxy fcxyVar) throws Throwable {
        edwe edweVar;
        fdap fdapVar2;
        if (fcxyVar instanceof edwe) {
            edweVar = (edwe) fcxyVar;
            int i = edweVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                edweVar.d = i - Integer.MIN_VALUE;
            } else {
                edweVar = new edwe(this, fcxyVar);
            }
        }
        Object obj = edweVar.b;
        Object obj2 = fcyl.a;
        int i2 = edweVar.d;
        if (i2 == 0) {
            fctl.b(obj);
            edweVar.a = fdapVar;
            edweVar.d = 1;
            fdapVar2 = fdapVar;
            if (fdlrVar.o(edweVar) == obj2) {
                return obj2;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Object obj3 = edweVar.a;
            fctl.b(obj);
            fdapVar2 = obj3;
        }
        fduf fdufVar = this.e;
        edwq edwqVar = (edwq) fdufVar.c();
        if (edwqVar instanceof edwn) {
            fdufVar.f(fdapVar2.invoke(edwqVar));
        }
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0127 A[Catch: Exception -> 0x0038, TryCatch #1 {Exception -> 0x0038, blocks: (B:12:0x0031, B:41:0x011d, B:43:0x0127, B:44:0x014d, B:47:0x0170, B:49:0x017c, B:50:0x01a7, B:51:0x01ac, B:52:0x01ad, B:53:0x01b2), top: B:75:0x0031 }] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x014d A[Catch: Exception -> 0x0038, TRY_LEAVE, TryCatch #1 {Exception -> 0x0038, blocks: (B:12:0x0031, B:41:0x011d, B:43:0x0127, B:44:0x014d, B:47:0x0170, B:49:0x017c, B:50:0x01a7, B:51:0x01ac, B:52:0x01ad, B:53:0x01b2), top: B:75:0x0031 }] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x01e2  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(InputStream inputStream, String str, String str2, fcxy fcxyVar) throws Throwable {
        edwh edwhVar;
        edwn edwnVar;
        String str3;
        eycf eycfVar;
        if (fcxyVar instanceof edwh) {
            edwhVar = (edwh) fcxyVar;
            int i = edwhVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                edwhVar.c = i - Integer.MIN_VALUE;
            } else {
                edwhVar = new edwh(this, fcxyVar);
            }
        }
        Object objC = edwhVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = edwhVar.c;
        if (i2 == 0) {
            fctl.b(objC);
            try {
                fduf fdufVar = this.e;
                if (!(fdufVar.c() instanceof edwn)) {
                    throw new IllegalStateException("Check failed.");
                }
                Object objC2 = fdufVar.c();
                objC2.getClass();
                edwn edwnVar2 = (edwn) objC2;
                try {
                    if (!this.i.a()) {
                        throw new IllegalStateException("Check failed.");
                    }
                    fdufVar.f(new edwp(edwnVar2.a, edwnVar2.b));
                    eycl eyclVar = new eycl(new BufferedInputStream(inputStream), -1L, 20000000);
                    eyce eyceVar = new eyce();
                    ecxu ecxuVar = this.m;
                    String str4 = edwnVar2.c;
                    Context context = ecxuVar.a;
                    Account[] accountArrJ = dbmq.j(context);
                    Account account = null;
                    int i3 = 0;
                    boolean z = false;
                    while (i3 < accountArrJ.length) {
                        Account account2 = accountArrJ[i3];
                        eycl eyclVar2 = eyclVar;
                        if (!fdbq.f(account2.name, str4)) {
                            account2 = account;
                        } else {
                            if (z) {
                                throw new IllegalArgumentException("Array contains more than one matching element.");
                            }
                            z = true;
                        }
                        i3++;
                        account = account2;
                        eyclVar = eyclVar2;
                    }
                    eycl eyclVar3 = eyclVar;
                    if (!z) {
                        throw new NoSuchElementException("Array contains no element matching the predicate.");
                    }
                    account.getClass();
                    String strD = dbmq.d(context, account, ecxuVar.b);
                    strD.getClass();
                    eyceVar.d("Authorization", a.v(strD, "Bearer "));
                    fczw fczwVar = fczx.a;
                    byte[] bytes = "99759172".getBytes(fdfy.a);
                    bytes.getClass();
                    eyceVar.d("X-Client-Pctx", fczx.c(fczwVar, bytes));
                    ListenableFuture listenableFutureB = this.k.b("https://myaccount.google.com/_/profilepicturepicker/upload", eyceVar, eyclVar3, str, new eydb(new eyda())).b();
                    listenableFutureB.getClass();
                    edwhVar.d = str2;
                    edwhVar.e = edwnVar2;
                    edwhVar.c = 1;
                    objC = fdxs.c(listenableFutureB, edwhVar);
                    if (objC == fcylVar) {
                        return fcylVar;
                    }
                    edwnVar = edwnVar2;
                    str3 = str2;
                    eycfVar = ((eycy) objC).b;
                    if (eycfVar.a == 200) {
                    }
                } catch (Exception e) {
                    e = e;
                    edwnVar = edwnVar2;
                    if (this.j.a()) {
                        ((ekrd) ((ekrd) a.i()).g(e).h("com/google/android/libraries/user/profile/quickeditor/data/ProfileRepositoryImpl", "uploadToScotty", 238, "ProfileRepositoryImpl.kt")).q("unexpected error while uploading to scotty");
                        this.e.f(new edwj(e));
                    }
                    return fctx.a;
                }
            } catch (IllegalStateException e2) {
                ((ekrd) ((ekrd) a.i()).g(e2).h("com/google/android/libraries/user/profile/quickeditor/data/ProfileRepositoryImpl", "uploadToScotty", 180, "ProfileRepositoryImpl.kt")).q("uploading to scotty while state is not ready");
                this.e.f(new edwj(e2));
                return fctx.a;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            edwnVar = edwhVar.e;
            String str5 = edwhVar.d;
            try {
                fctl.b(objC);
                str3 = str5;
                eycfVar = ((eycy) objC).b;
                if (eycfVar.a == 200) {
                    ((ekrd) a.i().h("com/google/android/libraries/user/profile/quickeditor/data/ProfileRepositoryImpl", "uploadToScotty", 213, "ProfileRepositoryImpl.kt")).t("error uploading to scotty: %s", eycfVar.c);
                    this.e.f(new edwj(new RuntimeException()));
                } else {
                    Object objF = this.l.f(new InputStreamReader(eycfVar.c), new etcz<Map<String, ? extends String>>() { // from class: edwi.1
                    });
                    objF.getClass();
                    Map map = (Map) objF;
                    fduf fdufVar2 = this.e;
                    Object obj = map.get("media_key");
                    if (obj == null) {
                        throw new IllegalArgumentException("Required value was null.");
                    }
                    String str6 = (String) obj;
                    Object obj2 = map.get("photo_url");
                    if (obj2 == null) {
                        throw new IllegalArgumentException("Required value was null.");
                    }
                    fdufVar2.f(new edwl(str6, (String) obj2, edwnVar.c, edwnVar.a, edwnVar.b, edwnVar.d, edwnVar.e, edwnVar.f, edwnVar.g, str3));
                }
            } catch (Exception e3) {
                e = e3;
                if (this.j.a() || this.i.a()) {
                    ((ekrd) ((ekrd) a.i()).g(e).h("com/google/android/libraries/user/profile/quickeditor/data/ProfileRepositoryImpl", "uploadToScotty", 238, "ProfileRepositoryImpl.kt")).q("unexpected error while uploading to scotty");
                    this.e.f(new edwj(e));
                } else {
                    this.e.f(edwn.a(edwnVar, null, false, false, 127));
                }
                return fctx.a;
            }
        }
        return fctx.a;
    }
}
