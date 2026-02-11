package defpackage;

import android.database.Cursor;
import android.database.MergeCursor;
import android.net.Uri;
import android.os.CancellationSignal;
import android.provider.ContactsContract;
import android.text.TextUtils;
import j$.util.Optional;
import j$.util.function.Function$CC;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.Callable;
import java.util.function.Function;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class bxum implements bxuh {
    private static final cqce e = cqce.g("Bugle", "ContactSearchApiImpl");
    public final cqiz b;
    public final eosc c;
    public final fcsu d;
    private final cpfe f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public bxum(cpfe cpfeVar, cqiz cqizVar, eosc eoscVar, fcsu fcsuVar) {
        this.f = cpfeVar;
        this.b = cqizVar;
        this.c = eoscVar;
        this.d = fcsuVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bxuh
    public final eiju a(final String str, final int i, final CancellationSignal cancellationSignal) {
        return TextUtils.isEmpty(str) ? eijx.e(new ArrayList()) : eijx.g(new Callable() { // from class: bxuk
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.concurrent.Callable
            public final Object call() {
                Cursor cursor;
                String str2 = str;
                CancellationSignal cancellationSignal2 = cancellationSignal;
                bxum bxumVar = this.a;
                cqiz cqizVar = bxumVar.b;
                cqiq cqiqVar = new cqiq(cqiz.k(str2) ? cqizVar.h(ContactsContract.CommonDataKinds.Email.CONTENT_FILTER_URI, str2, cqjb.a, cancellationSignal2) : cqizVar.i(str2, cancellationSignal2), cqizVar.g(str2, cqjb.d(), cancellationSignal2));
                cqjc cqjcVar = cqiqVar.a;
                cqjc cqjcVar2 = cqiqVar.b;
                Cursor cursor2 = ((cqip) cqjcVar).a;
                boolean z = true;
                if (cursor2 != null && (cursor = ((cqip) cqjcVar2).a) != null && cursor2.getCount() > 0 && cursor.getCount() > 0) {
                    z = false;
                }
                int i2 = ekgb.d;
                ekfw ekfwVar = new ekfw();
                if (cursor2 != null) {
                    ekfwVar.h(cursor2);
                }
                Cursor cursor3 = ((cqip) cqjcVar2).a;
                if (cursor3 != null) {
                    ekfwVar.h(cursor3);
                }
                Cursor[] cursorArr = (Cursor[]) ekfwVar.g().toArray(new Cursor[0]);
                return bxumVar.b(cursorArr.length == 0 ? null : new MergeCursor(cursorArr), z, i);
            }
        }, this.c);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0055 A[Catch: all -> 0x00dc, TryCatch #0 {all -> 0x00dc, blocks: (B:5:0x0015, B:10:0x0021, B:12:0x0034, B:17:0x003e, B:19:0x0055, B:21:0x0060, B:23:0x0092, B:25:0x0098, B:30:0x00a6, B:34:0x00bc, B:33:0x00b7, B:37:0x00cb, B:38:0x00d0, B:39:0x00d7), top: B:50:0x0015 }] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00a6 A[Catch: all -> 0x00dc, TryCatch #0 {all -> 0x00dc, blocks: (B:5:0x0015, B:10:0x0021, B:12:0x0034, B:17:0x003e, B:19:0x0055, B:21:0x0060, B:23:0x0092, B:25:0x0098, B:30:0x00a6, B:34:0x00bc, B:33:0x00b7, B:37:0x00cb, B:38:0x00d0, B:39:0x00d7), top: B:50:0x0015 }] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00d0 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00cb A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00c9 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final List b(Cursor cursor, boolean z, int i) {
        int i2;
        Optional map;
        ArrayList arrayList = new ArrayList();
        HashSet hashSet = new HashSet();
        if (cursor != null) {
            i2 = 0;
            while (cursor.moveToNext() && i2 < 5000 && i2 < i) {
                try {
                    String string = cursor.getString(3);
                    if (((Boolean) a.e()).booleanValue()) {
                        if (bbcf.c(string)) {
                            continue;
                        } else {
                            String string2 = cursor.getString(6);
                            map = Optional.ofNullable(string).map(new Function() { // from class: bxui
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // java.util.function.Function
                                /* renamed from: andThen */
                                public final /* synthetic */ Function mo536andThen(Function function) {
                                    return Function$CC.$default$andThen(this, function);
                                }

                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // java.util.function.Function
                                public final Object apply(Object obj) {
                                    return ((alrj) this.a.d.b()).n((String) obj);
                                }

                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                public final /* synthetic */ Function compose(Function function) {
                                    return Function$CC.$default$compose(this, function);
                                }
                            });
                            Optional.empty();
                            if (map != null) {
                                throw new NullPointerException("Null messagingIdentity");
                            }
                            if (hashSet.add(new bxtu(string2, map))) {
                                i2++;
                                cqiz cqizVar = this.b;
                                long j = cursor.getLong(0);
                                String string3 = cursor.getString(1);
                                String string4 = cursor.getString(2);
                                String string5 = cursor.getString(3);
                                int i3 = cursor.getInt(4);
                                String string6 = cursor.getString(5);
                                String string7 = cursor.getString(6);
                                qxf qxfVarL = null;
                                qxfVarL = null;
                                qxfVarL = null;
                                if (((Boolean) bxuh.a.e()).booleanValue()) {
                                    if (!TextUtils.isEmpty(string5) && string5.trim().length() != 0) {
                                        qxfVarL = cqizVar.l(string3, ((alrj) cqizVar.e.b()).n(string5), i3, string6, j, string7, -1L, j, string4 != null ? Uri.parse(string4) : null, true);
                                    }
                                    if (qxfVarL == null) {
                                        arrayList.add(qxfVarL);
                                    }
                                } else {
                                    if (string5 == null) {
                                    }
                                    if (qxfVarL == null) {
                                    }
                                }
                            }
                        }
                    } else if (string != null) {
                        String string22 = cursor.getString(6);
                        map = Optional.ofNullable(string).map(new Function() { // from class: bxui
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.util.function.Function
                            /* renamed from: andThen */
                            public final /* synthetic */ Function mo536andThen(Function function) {
                                return Function$CC.$default$andThen(this, function);
                            }

                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.util.function.Function
                            public final Object apply(Object obj) {
                                return ((alrj) this.a.d.b()).n((String) obj);
                            }

                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            public final /* synthetic */ Function compose(Function function) {
                                return Function$CC.$default$compose(this, function);
                            }
                        });
                        Optional.empty();
                        if (map != null) {
                        }
                    }
                } finally {
                    cursor.close();
                }
            }
        } else {
            i2 = 0;
        }
        if (!z) {
            Collections.sort(arrayList, this.f);
        }
        if (i2 == 5000) {
            e.q(String.format(Locale.US, "Relevant contact results size is bigger or equal to %d", 5000));
        }
        return arrayList;
    }
}
