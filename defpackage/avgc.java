package defpackage;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.provider.ContactsContract;
import com.google.android.ims.rcsservice.businessinfo.BusinessInfoDatabaseConstants;
import com.google.android.ims.rcsservice.chatsession.message.ConversationSuggestion;
import j$.time.Instant;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class avgc implements avdr {
    public final Executor d;
    public final egxv e;
    public final fcsu f;
    public final fcsu g;
    private final Context m;
    private final fcyh n;
    private final fcsu o;
    private final fcsu p;
    private final fcsu q;
    private final fcsu r;
    public static final String[] a = {"_id", "contact_id", "lookup", "sort_key", "phonebook_label", "phonebook_bucket", "display_name", "name_raw_contact_id", "data1", "data4", "data2", "data3", "photo_uri", "photo_thumb_uri", "photo_file_id", "contact_last_updated_timestamp"};
    private static final String[] h = {"data_id", "contact_id", "lookup", "sort_key", "display_name", "number", "normalized_number", BusinessInfoDatabaseConstants.BusinessInfoPropertiesTableConstants.Columns.TYPE, ConversationSuggestion.SUGGESTION_PROPERTY_MAP_LABEL, "photo_uri", "photo_thumb_uri", "photo_file_id"};
    public static final String[] b = {"_id", "contact_id", "lookup", "sort_key", "phonebook_label", "phonebook_bucket", "display_name", "name_raw_contact_id", "data1", "data4", "data2", "data3", "photo_uri", "photo_thumb_uri", "contact_last_updated_timestamp"};
    public static final String[] c = {"_id", "contact_id", "lookup", "sort_key", "phonebook_label", "phonebook_bucket", "data4", "name_raw_contact_id", "data1", "data2", "data3", "photo_uri", "photo_thumb_uri", "photo_file_id", "contact_last_updated_timestamp"};
    private static final String[] i = {"contact_id", "data1", "data2", "data3"};
    private static final String[] j = {"contact_id", "data2", "data1"};
    private static final String[] k = {"_id", "contact_id", "mimetype"};
    private static final List l = fcva.b(avgg.a.b);

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public avgc(Context context, fcyh fcyhVar, fcsu fcsuVar, fcsu fcsuVar2, Executor executor, egxv egxvVar, @apqh fcsu fcsuVar3, fcsu fcsuVar4, fcsu fcsuVar5, fcsu fcsuVar6) {
        context.getClass();
        fcyhVar.getClass();
        fcsuVar.getClass();
        fcsuVar2.getClass();
        executor.getClass();
        egxvVar.getClass();
        fcsuVar3.getClass();
        fcsuVar4.getClass();
        fcsuVar6.getClass();
        this.m = context;
        this.n = fcyhVar;
        this.o = fcsuVar;
        this.p = fcsuVar2;
        this.d = executor;
        this.e = egxvVar;
        this.f = fcsuVar3;
        this.g = fcsuVar4;
        this.q = fcsuVar5;
        this.r = fcsuVar6;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final ehvv C(avef avefVar) {
        ehvw ehvwVarH = H();
        J(ehvwVarH, avefVar);
        return ehvwVarH.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final ehvv D(List list, avef avefVar) {
        ehvw ehvwVarH = H();
        I(ehvwVarH, "contact_id", list);
        ehvwVarH.b(" AND ");
        J(ehvwVarH, avefVar);
        return ehvwVarH.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final ehvv E(Instant instant, avef avefVar) {
        ehvw ehvwVarH = H();
        ehvwVarH.b("contact_last_updated_timestamp > ? AND ");
        J(ehvwVarH, avefVar);
        ehvwVarH.c(String.valueOf(instant.toEpochMilli()));
        return ehvwVarH.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final ehvv F(List list, avef avefVar) {
        ehvw ehvwVarH = H();
        I(ehvwVarH, "_id", list);
        ehvwVarH.b(" AND ");
        J(ehvwVarH, avefVar);
        return ehvwVarH.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final Uri G(avej avejVar, Uri uri) {
        Integer num = avejVar.p;
        Uri uriBuild = uri.buildUpon().appendQueryParameter("am_photo_id", (num == null || ContactsContract.Contacts.isEnterpriseContactId(avejVar.b)) ? String.valueOf(((cogw) this.q.b()).f().toEpochMilli()) : num.toString()).build();
        uriBuild.getClass();
        return uriBuild;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final ehvw H() {
        ehvw ehvwVar = new ehvw();
        ehvwVar.b("(account_type NOT IN ('com.whatsapp', 'com.google.android.apps.tachyon', 'org.thoughtcrime.securesms') OR ");
        ehvwVar.b("account_type IS NULL) AND ");
        return ehvwVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final void I(ehvw ehvwVar, String str, List list) {
        int i2 = 0;
        if (list.size() == 1) {
            ehvwVar.b(str);
            ehvwVar.b(" = ?");
            ehvwVar.c(list.get(0).toString());
            return;
        }
        ehvwVar.b(str);
        ehvwVar.b(" IN (");
        for (Object obj : list) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                fcva.m();
            }
            ehvwVar.b("?");
            if (i2 < list.size() - 1) {
                ehvwVar.b(",");
            }
            ehvwVar.c(obj.toString());
            i2 = i3;
        }
        ehvwVar.b(")");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final void J(ehvw ehvwVar, avef avefVar) {
        int iOrdinal = avefVar.ordinal();
        if (iOrdinal == 0) {
            ehvwVar.b("data1 IS NOT NULL");
        } else {
            if (iOrdinal != 1) {
                throw new fctg();
            }
            ehvwVar.b("data1 IS NOT NULL");
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A(ehvv ehvvVar, final avef avefVar, fcxy fcxyVar) {
        avga avgaVar;
        Throwable th;
        eieu eieuVar;
        Uri uri;
        if (fcxyVar instanceof avga) {
            avgaVar = (avga) fcxyVar;
            int i2 = avgaVar.c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                avgaVar.c = i2 - Integer.MIN_VALUE;
            } else {
                avgaVar = new avga(this, fcxyVar);
            }
        }
        avga avgaVar2 = avgaVar;
        Object obj = avgaVar2.a;
        Object obj2 = fcyl.a;
        int i3 = avgaVar2.c;
        if (i3 != 0) {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            eieuVar = avgaVar2.d;
            try {
                fctl.b(obj);
                fczl.a(eieuVar, null);
                return obj;
            } catch (Throwable th2) {
                th = th2;
                try {
                    throw th;
                } catch (Throwable th3) {
                    fczl.a(eieuVar, th);
                    throw th3;
                }
            }
        }
        fctl.b(obj);
        eieu eieuVarA = eiiy.a("Cp2DataService#queryRawContacts");
        try {
            int iOrdinal = avefVar.ordinal();
            if (iOrdinal == 0) {
                uri = ContactsContract.CommonDataKinds.Phone.CONTENT_URI;
                uri.getClass();
            } else {
                if (iOrdinal != 1) {
                    throw null;
                }
                uri = ContactsContract.CommonDataKinds.Email.CONTENT_URI;
                uri.getClass();
            }
            Object objB = this.g.b();
            objB.getClass();
            String[] strArrB = avefVar.b(((Boolean) objB).booleanValue());
            fdap fdapVar = new fdap() { // from class: avdy
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdap
                public final Object invoke(Object obj3) {
                    Cursor cursor = (Cursor) obj3;
                    cursor.getClass();
                    return this.a.r(cursor, avefVar);
                }
            };
            avgaVar2.d = eieuVarA;
            avgaVar2.c = 1;
            Object objZ = z(uri, strArrB, ehvvVar, fdapVar, avgaVar2);
            if (objZ == obj2) {
                return obj2;
            }
            obj = objZ;
            eieuVar = eieuVarA;
            fczl.a(eieuVar, null);
            return obj;
        } catch (Throwable th4) {
            th = th4;
            eieuVar = eieuVarA;
            throw th;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final List B(List list, Map map, Map map2, ekhe ekheVar) {
        ArrayList arrayList = new ArrayList(fcva.p(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            avej avejVar = (avej) it.next();
            Long lValueOf = Long.valueOf(avejVar.b);
            avel avelVar = (avel) map.get(lValueOf);
            avek avekVar = (avek) map2.get(lValueOf);
            ekfn ekfnVarC = ekheVar.c(lValueOf);
            ekfnVarC.getClass();
            arrayList.add(q(avejVar, avelVar, avekVar, ekfnVarC));
        }
        return arrayList;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.avdr
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(fcxy fcxyVar) throws Throwable {
        aven avenVar;
        eieu eieuVar;
        Throwable th;
        if (fcxyVar instanceof aven) {
            avenVar = (aven) fcxyVar;
            int i2 = avenVar.c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                avenVar.c = i2 - Integer.MIN_VALUE;
            } else {
                avenVar = new aven(this, fcxyVar);
            }
        }
        aven avenVar2 = avenVar;
        Object obj = avenVar2.a;
        Object obj2 = fcyl.a;
        int i3 = avenVar2.c;
        boolean z = true;
        if (i3 == 0) {
            fctl.b(obj);
            if (!eicg.b(avenVar2.u())) {
                throw new IllegalStateException("TikTok trace may not live through suspension without TikTok provided CoroutineContext");
            }
            eieu eieuVarH = eiiy.h("Cp2DataService#hasManagedProfileContactDirectory");
            try {
                Uri uri = ContactsContract.Directory.ENTERPRISE_CONTENT_URI;
                uri.getClass();
                ehvv ehvvVarA = new ehvw().a();
                fdap fdapVar = new fdap() { // from class: avds
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdap
                    public final Object invoke(Object obj3) {
                        Cursor cursor = (Cursor) obj3;
                        String[] strArr = avgc.a;
                        cursor.getClass();
                        return Long.valueOf(cursor.getLong(0));
                    }
                };
                avenVar2.d = eieuVarH;
                avenVar2.c = 1;
                Object objZ = z(uri, new String[]{"_id"}, ehvvVarA, fdapVar, avenVar2);
                if (objZ == obj2) {
                    return obj2;
                }
                eieuVar = eieuVarH;
                obj = objZ;
            } catch (Throwable th2) {
                th = th2;
                eieuVar = eieuVarH;
                th = th;
                throw th;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            eieuVar = avenVar2.d;
            try {
                fctl.b(obj);
            } catch (Throwable th3) {
                th = th3;
                th = th;
                try {
                    throw th;
                } catch (Throwable th4) {
                    fczl.a(eieuVar, th);
                    throw th4;
                }
            }
        }
        Iterable iterable = (Iterable) obj;
        if ((iterable instanceof Collection) && ((Collection) iterable).isEmpty()) {
            z = false;
        } else {
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                if (ContactsContract.Directory.isEnterpriseDirectoryId(((Number) it.next()).longValue())) {
                    break;
                }
            }
            z = false;
        }
        Boolean boolValueOf = Boolean.valueOf(z);
        fczl.a(eieuVar, null);
        return boolValueOf;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.avdr
    public final Object b(fcxy fcxyVar) {
        return fdin.a(eicg.a(this.n), new aveo(null, this), fcxyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.avdr
    public final Object c(fcxy fcxyVar) {
        return fdin.a(eicg.a(this.n), new avep(null, this), fcxyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.avdr
    public final Object d(fcxy fcxyVar) {
        return fdin.a(eicg.a(this.n), new aves(null, this), fcxyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.avdr
    public final Object e(Instant instant, fcxy fcxyVar) {
        return fdin.a(eicg.a(this.n), new avew(null, this, instant), fcxyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.avdr
    public final Object f(Instant instant, fcxy fcxyVar) {
        return fdin.a(eicg.a(this.n), new avex(null, instant, this), fcxyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.avdr
    public final Object g(Instant instant, fcxy fcxyVar) {
        return fdin.a(eicg.a(this.n), new avez(null, instant, this), fcxyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.avdr
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object h(Instant instant, fcxy fcxyVar) throws Throwable {
        avfb avfbVar;
        Throwable th;
        eieu eieuVar;
        if (fcxyVar instanceof avfb) {
            avfbVar = (avfb) fcxyVar;
            int i2 = avfbVar.c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                avfbVar.c = i2 - Integer.MIN_VALUE;
            } else {
                avfbVar = new avfb(this, fcxyVar);
            }
        }
        avfb avfbVar2 = avfbVar;
        Object obj = avfbVar2.a;
        Object obj2 = fcyl.a;
        int i3 = avfbVar2.c;
        if (i3 == 0) {
            fctl.b(obj);
            if (!eicg.b(avfbVar2.u())) {
                throw new IllegalStateException("TikTok trace may not live through suspension without TikTok provided CoroutineContext");
            }
            eieu eieuVarH = eiiy.h("Cp2DataService#queryChangedEnterpriseContacts");
            try {
                avef avefVar = avef.a;
                int iOrdinal = avefVar.ordinal();
                if (iOrdinal != 0) {
                    if (iOrdinal != 1) {
                        throw null;
                    }
                    throw null;
                }
                Uri uri = ContactsContract.CommonDataKinds.Phone.ENTERPRISE_CONTENT_URI;
                uri.getClass();
                Object objB = this.g.b();
                objB.getClass();
                String[] strArrB = avefVar.b(((Boolean) objB).booleanValue());
                ehvv ehvvVarE = E(instant, avefVar);
                fdap fdapVar = new fdap() { // from class: avdx
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdap
                    public final Object invoke(Object obj3) {
                        avgc avgcVar;
                        avej avejVarR;
                        Cursor cursor = (Cursor) obj3;
                        cursor.getClass();
                        if (!ContactsContract.Contacts.isEnterpriseContactId(cursor.getLong(1)) || (avejVarR = (avgcVar = this.a).r(cursor, avef.a)) == null) {
                            return null;
                        }
                        int i4 = ekgb.d;
                        ekgb ekgbVar = ekoe.a;
                        ekgbVar.getClass();
                        return avgcVar.q(avejVarR, null, null, ekgbVar);
                    }
                };
                avfbVar2.d = eieuVarH;
                avfbVar2.c = 1;
                Object objS = s(uri, strArrB, ehvvVarE, "contact_id ASC", fdapVar, avfbVar2);
                if (objS == obj2) {
                    return obj2;
                }
                obj = objS;
                eieuVar = eieuVarH;
            } catch (Throwable th2) {
                th = th2;
                eieuVar = eieuVarH;
                throw th;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            eieuVar = avfbVar2.d;
            try {
                fctl.b(obj);
            } catch (Throwable th3) {
                th = th3;
                try {
                    throw th;
                } catch (Throwable th4) {
                    fczl.a(eieuVar, th);
                    throw th4;
                }
            }
        }
        aveg avegVar = (aveg) obj;
        fczl.a(eieuVar, null);
        return avegVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.avdr
    public final Object i(List list, fcxy fcxyVar) {
        return fdin.a(eicg.a(this.n), new avff(null, list, this), fcxyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.avdr
    public final Object j(List list, fcxy fcxyVar) {
        Object objB = this.p.b();
        objB.getClass();
        return fdin.a(eicg.a((fcyh) objB), new avfi(null, list, this), fcxyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.avdr
    public final Object k(List list, fcxy fcxyVar) {
        return fdin.a(eicg.a(this.n), new avfk(null, this, list), fcxyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.avdr
    public final Object l(Instant instant, fcxy fcxyVar) {
        return fdin.a(eicg.a(this.n), new avfr(null, instant, this), fcxyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.avdr
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m(Instant instant, fcxy fcxyVar) throws Throwable {
        avfu avfuVar;
        if (fcxyVar instanceof avfu) {
            avfuVar = (avfu) fcxyVar;
            int i2 = avfuVar.c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                avfuVar.c = i2 - Integer.MIN_VALUE;
            } else {
                avfuVar = new avfu(this, fcxyVar);
            }
        }
        Object objA = avfuVar.a;
        fcyl fcylVar = fcyl.a;
        int i3 = avfuVar.c;
        if (i3 == 0) {
            fctl.b(objA);
            fcyh fcyhVarA = eicg.a(this.n);
            avft avftVar = new avft(null, instant, this);
            avfuVar.c = 1;
            objA = fdin.a(fcyhVarA, avftVar, avfuVar);
            if (objA == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objA);
        }
        objA.getClass();
        return objA;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.avdr
    public final Object n(Instant instant, fcxy fcxyVar) {
        return fdin.a(eicg.a(this.n), new avfw(null, instant, this), fcxyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.avdr
    public final Object o(List list, fcxy fcxyVar) {
        return eicj.a(this.n, new avfy(this, list, null), fcxyVar);
    }

    /* JADX DEBUG: Another duplicated slice has different insns count: {[]}, finally: {[THROW, INVOKE, MOVE_EXCEPTION, THROW, MOVE_EXCEPTION] complete} */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00d7 A[Catch: all -> 0x00e5, TRY_LEAVE, TryCatch #1 {all -> 0x00e5, blocks: (B:30:0x00bc, B:32:0x00c2, B:33:0x00c7, B:35:0x00cd, B:36:0x00d0, B:39:0x00d7), top: B:58:0x00bc, outer: #0 }] */
    @Override // defpackage.avdr
    @fcsv
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final List p(alqm alqmVar) throws IOException {
        aveh avehVar;
        List listB;
        List arrayList;
        eieu eieuVarA = eiiy.a("Cp2DataService#lookupMatchingContactsSync");
        try {
            String strJ = alqmVar.j();
            if (strJ.length() == 0) {
                strJ = null;
            }
            if (strJ == null) {
                avehVar = null;
            } else {
                final avef avefVar = alqmVar.a() == alwk.EMAIL ? avef.b : avef.a;
                boolean z = Build.VERSION.SDK_INT >= 34;
                int iOrdinal = avefVar.ordinal();
                if (iOrdinal == 0) {
                    avehVar = new aveh(avefVar.a(strJ, z), h, new ehvw().a(), new fdap() { // from class: avdz
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.fdap
                        public final Object invoke(Object obj) {
                            String str;
                            String str2;
                            Cursor cursor = (Cursor) obj;
                            String[] strArr = avgc.a;
                            cursor.getClass();
                            long j2 = cursor.getLong(0);
                            long j3 = cursor.getLong(1);
                            String string = cursor.getString(2);
                            String string2 = cursor.getString(3);
                            String string3 = cursor.getString(4);
                            String string4 = cursor.getString(5);
                            String string5 = cursor.getString(6);
                            int i2 = cursor.getInt(7);
                            String string6 = cursor.isNull(8) ? null : cursor.getString(8);
                            String str3 = (string6 == null || true == fdgn.H(string6)) ? null : string6;
                            String string7 = cursor.getString(9);
                            String string8 = cursor.getString(10);
                            Integer numValueOf = cursor.isNull(11) ? null : Integer.valueOf(cursor.getInt(11));
                            if (string3 != null) {
                                str = string2;
                                str2 = string3;
                            } else if (string4 == null) {
                                string3 = "";
                                str = string2;
                                str2 = string3;
                            } else {
                                str = string2;
                                str2 = string4;
                            }
                            string.getClass();
                            return new avej(j2, j3, string, str == null ? str2 : str, "", 0L, str2, null, string4, string5, null, i2, str3, string7, string8, numValueOf, 0L);
                        }
                    });
                } else {
                    if (iOrdinal != 1) {
                        throw new fctg();
                    }
                    Uri uriA = avefVar.a(strJ, z);
                    Object objB = this.g.b();
                    objB.getClass();
                    avehVar = new aveh(uriA, avefVar.b(((Boolean) objB).booleanValue()), C(avefVar), new fdap() { // from class: avea
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.fdap
                        public final Object invoke(Object obj) {
                            Cursor cursor = (Cursor) obj;
                            cursor.getClass();
                            return this.a.r(cursor, avefVar);
                        }
                    });
                }
            }
            if (avehVar != null) {
                Uri uri = avehVar.a;
                String[] strArr = avehVar.b;
                ehvv ehvvVar = avehVar.c;
                fdap fdapVar = avehVar.d;
                Context context = this.m;
                String strA = ehvvVar.a();
                Object[] objArrB = ehvvVar.b();
                objArrB.getClass();
                ArrayList arrayList2 = new ArrayList(objArrB.length);
                for (Object obj : objArrB) {
                    arrayList2.add(obj.toString());
                }
                Cursor cursorA = new bacf(context, uri, strArr, strA, (String[]) arrayList2.toArray(new String[0]), null).a();
                if (cursorA != null) {
                    try {
                        if (cursorA.moveToFirst()) {
                            arrayList = new ArrayList();
                            do {
                                Object objInvoke = fdapVar.invoke(cursorA);
                                if (objInvoke != null) {
                                    arrayList.add(objInvoke);
                                }
                            } while (cursorA.moveToNext());
                        } else {
                            arrayList = fcvo.a;
                        }
                        fczl.a(cursorA, null);
                        fcvp fcvpVar = fcvp.a;
                        listB = B(arrayList, fcvpVar, fcvpVar, ekdy.a);
                    } finally {
                    }
                }
            } else {
                listB = fcvo.a;
            }
            fczl.a(eieuVarA, null);
            return listB;
        } finally {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final avdp q(avej avejVar, avel avelVar, avek avekVar, ekfn ekfnVar) {
        Uri uriG;
        Uri uri;
        Uri uriG2;
        Uri uri2;
        Uri uri3;
        Uri uri4;
        String str = avelVar != null ? avelVar.b : avejVar.g;
        String str2 = avejVar.d;
        String str3 = avejVar.e;
        long j2 = avejVar.f;
        String str4 = avelVar != null ? avelVar.c : null;
        String str5 = avelVar != null ? avelVar.d : null;
        String str6 = avejVar.i;
        String str7 = avejVar.j;
        String str8 = avejVar.k;
        int i2 = avejVar.l;
        String str9 = avejVar.m;
        fcsu fcsuVar = this.r;
        if (((aqis) fcsuVar.b()).a()) {
            String str10 = avejVar.n;
            if (str10 != null && (uri4 = Uri.parse(str10)) != null) {
                uriG = G(avejVar, uri4);
                uri = uriG;
            }
            uri = null;
        } else {
            String str11 = avejVar.n;
            if (str11 != null) {
                uriG = Uri.parse(str11);
                uri = uriG;
            }
            uri = null;
        }
        if (((aqis) fcsuVar.b()).a()) {
            String str12 = avejVar.o;
            if (str12 != null && (uri3 = Uri.parse(str12)) != null) {
                uriG2 = G(avejVar, uri3);
                uri2 = uriG2;
            }
            uri2 = null;
        } else {
            String str13 = avejVar.o;
            if (str13 != null) {
                uriG2 = Uri.parse(str13);
                uri2 = uriG2;
            }
            uri2 = null;
        }
        Integer num = avejVar.p;
        String str14 = avekVar != null ? avekVar.a : null;
        String str15 = avekVar != null ? avekVar.b : null;
        String str16 = avejVar.c;
        long j3 = avejVar.b;
        long j4 = avejVar.a;
        Instant instantOfEpochMilli = Instant.ofEpochMilli(avejVar.q);
        instantOfEpochMilli.getClass();
        return new avdp(j4, j3, str16, str, str2, str3, j2, str4, str5, str6, str7, str8, i2, str9, uri, uri2, num, str14, str15, instantOfEpochMilli, ekfnVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r19v0, resolved type: avej */
    /* JADX DEBUG: Multi-variable search result rejected for r19v1, resolved type: avej */
    /* JADX DEBUG: Multi-variable search result rejected for r19v3, resolved type: avej */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00d9 A[PHI: r3
      0x00d9: PHI (r3v4 int) = (r3v3 int), (r3v11 int) binds: [B:28:0x00bf, B:31:0x00c9] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0126  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final avej r(Cursor cursor, avef avefVar) {
        String string;
        avej avejVar;
        boolean z;
        String string2;
        String str;
        String string3;
        String string4;
        Integer numValueOf;
        long j2;
        long j3 = cursor.getLong(0);
        long j4 = cursor.getLong(1);
        String string5 = cursor.getString(2);
        String string6 = cursor.getString(3);
        String string7 = cursor.getString(4);
        long j5 = cursor.getLong(5);
        String string8 = cursor.getString(6);
        String string9 = null;
        Long lValueOf = cursor.isNull(7) ? null : Long.valueOf(cursor.getLong(7));
        avef avefVar2 = avef.a;
        int i2 = 8;
        if (avefVar == avefVar2) {
            string = cursor.getString(8);
            i2 = 9;
        } else {
            string = null;
        }
        if (avefVar == avefVar2) {
            avejVar = 0;
            string9 = cursor.getString(i2);
            i2++;
        } else {
            avejVar = 0;
        }
        if (avefVar == avef.b) {
            string2 = cursor.getString(i2);
            i2++;
            z = 4;
        } else {
            z = 4;
            string2 = avejVar;
        }
        int i3 = i2 + 1;
        String str2 = string;
        int i4 = cursor.getInt(i2);
        int i5 = i2 + 2;
        String string10 = cursor.isNull(i3) ? avejVar : cursor.getString(i3);
        if (string10 != null) {
            str = string6;
            if (true == fdgn.H(string10)) {
            }
            string3 = cursor.getString(i5);
            int i6 = i2 + 4;
            string4 = cursor.getString(i2 + 3);
            if (((Boolean) this.g.b()).booleanValue()) {
                numValueOf = avejVar;
            } else {
                int i7 = i2 + 5;
                if (cursor.isNull(i6)) {
                    i6 = i7;
                    numValueOf = avejVar;
                } else {
                    numValueOf = Integer.valueOf(cursor.getInt(i2 + 4));
                    i6 = i7;
                }
            }
            j2 = cursor.getLong(i6);
            if ((str2 != null && ((Boolean) avbs.a.e()).booleanValue()) || ((str == null || string8 == null) && ((Boolean) avbs.b.e()).booleanValue())) {
                return avejVar;
            }
            if (string8 == null) {
                int iOrdinal = avefVar.ordinal();
                if (iOrdinal == 0) {
                    str2.getClass();
                    string8 = str2;
                } else {
                    if (iOrdinal != 1) {
                        throw new fctg();
                    }
                    string2.getClass();
                    string8 = string2;
                }
            }
            string5.getClass();
            String str3 = str == null ? string8 : str;
            string7.getClass();
            return new avej(j3, j4, string5, str3, string7, j5, string8, lValueOf, str2, string9, string2, i4, string10, string3, string4, numValueOf, j2);
        }
        str = string6;
        string10 = avejVar;
        string3 = cursor.getString(i5);
        int i62 = i2 + 4;
        string4 = cursor.getString(i2 + 3);
        if (((Boolean) this.g.b()).booleanValue()) {
        }
        j2 = cursor.getLong(i62);
        if (str2 != null) {
            if (string8 == null) {
            }
            string5.getClass();
            if (str == null) {
            }
            string7.getClass();
            return new avej(j3, j4, string5, str3, string7, j5, string8, lValueOf, str2, string9, string2, i4, string10, string3, string4, numValueOf, j2);
        }
        if (string8 == null) {
        }
        string5.getClass();
        if (str == null) {
        }
        string7.getClass();
        return new avej(j3, j4, string5, str3, string7, j5, string8, lValueOf, str2, string9, string2, i4, string10, string3, string4, numValueOf, j2);
        return avejVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object s(Uri uri, String[] strArr, ehvv ehvvVar, String str, fdap fdapVar, fcxy fcxyVar) throws Throwable {
        avem avemVar;
        if (fcxyVar instanceof avem) {
            avemVar = (avem) fcxyVar;
            int i2 = avemVar.c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                avemVar.c = i2 - Integer.MIN_VALUE;
            } else {
                avemVar = new avem(this, fcxyVar);
            }
        }
        Object objHJ = avemVar.a;
        fcyl fcylVar = fcyl.a;
        int i3 = avemVar.c;
        if (i3 == 0) {
            fctl.b(objHJ);
            eopy eopyVarA = this.e.a(uri, strArr, ehvvVar, str);
            Object objB = this.o.b();
            objB.getClass();
            fcyh fcyhVarB = auus.b(eopyVarA, (fdjx) objB);
            avemVar.d = (avdx) fdapVar;
            avemVar.c = 1;
            objHJ = ((fdme) fcyhVarB).hJ(avemVar);
            if (objHJ == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fdapVar = avemVar.d;
            fctl.b(objHJ);
        }
        Cursor cursor = (Cursor) objHJ;
        cursor.getClass();
        return new aveg(cursor, fdapVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object t(Instant instant, fcxy fcxyVar) throws Throwable {
        avev avevVar;
        Throwable th;
        eieu eieuVar;
        if (fcxyVar instanceof avev) {
            avevVar = (avev) fcxyVar;
            int i2 = avevVar.c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                avevVar.c = i2 - Integer.MIN_VALUE;
            } else {
                avevVar = new avev(this, fcxyVar);
            }
        }
        avev avevVar2 = avevVar;
        Object obj = avevVar2.a;
        Object obj2 = fcyl.a;
        int i3 = avevVar2.c;
        if (i3 == 0) {
            fctl.b(obj);
            eieu eieuVarA = eiiy.a("Cp2DataService#queryChangedContactIds");
            try {
                ehvw ehvwVar = new ehvw();
                ehvwVar.b("contact_last_updated_timestamp > ?");
                ehvwVar.c(String.valueOf(instant.toEpochMilli()));
                ehvv ehvvVarA = ehvwVar.a();
                Uri uri = ContactsContract.Contacts.CONTENT_URI;
                uri.getClass();
                fdap fdapVar = new fdap() { // from class: avdw
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdap
                    public final Object invoke(Object obj3) {
                        Cursor cursor = (Cursor) obj3;
                        String[] strArr = avgc.a;
                        cursor.getClass();
                        return Long.valueOf(cursor.getLong(0));
                    }
                };
                avevVar2.d = eieuVarA;
                avevVar2.c = 1;
                Object objZ = z(uri, new String[]{"_id"}, ehvvVarA, fdapVar, avevVar2);
                if (objZ == obj2) {
                    return obj2;
                }
                obj = objZ;
                eieuVar = eieuVarA;
            } catch (Throwable th2) {
                th = th2;
                eieuVar = eieuVarA;
                throw th;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            eieuVar = avevVar2.d;
            try {
                fctl.b(obj);
            } catch (Throwable th3) {
                th = th3;
                try {
                    throw th;
                } catch (Throwable th4) {
                    fczl.a(eieuVar, th);
                    throw th4;
                }
            }
        }
        List list = (List) obj;
        fczl.a(eieuVar, null);
        return list;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(List list, fcxy fcxyVar) throws Throwable {
        avfc avfcVar;
        Throwable th;
        eieu eieuVar;
        Object next;
        Object next2;
        if (fcxyVar instanceof avfc) {
            avfcVar = (avfc) fcxyVar;
            int i2 = avfcVar.c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                avfcVar.c = i2 - Integer.MIN_VALUE;
            } else {
                avfcVar = new avfc(this, fcxyVar);
            }
        }
        avfc avfcVar2 = avfcVar;
        Object obj = avfcVar2.a;
        Object obj2 = fcyl.a;
        int i3 = avfcVar2.c;
        if (i3 == 0) {
            fctl.b(obj);
            eieu eieuVarA = eiiy.a("Cp2DataService#queryEvents");
            try {
                Uri uri = ContactsContract.Data.CONTENT_URI;
                uri.getClass();
                String[] strArr = j;
                ehvw ehvwVarH = H();
                I(ehvwVarH, "contact_id", list);
                ehvwVarH.b(" AND data2 IS NOT NULL");
                ehvwVarH.b(" AND data1 IS NOT NULL");
                ehvwVarH.b(" AND mimetype = ?");
                ehvwVarH.c("vnd.android.cursor.item/contact_event");
                ehvv ehvvVarA = ehvwVarH.a();
                fdap fdapVar = new fdap() { // from class: avdu
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdap
                    public final Object invoke(Object obj3) {
                        Cursor cursor = (Cursor) obj3;
                        String[] strArr2 = avgc.a;
                        cursor.getClass();
                        long j2 = cursor.getLong(0);
                        int i4 = cursor.getInt(1);
                        String string = cursor.getString(2);
                        List listG = fcva.g(Long.valueOf(j2), Integer.valueOf(i4), string);
                        if (!listG.isEmpty()) {
                            Iterator it = listG.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    break;
                                }
                                if (it.next() == null) {
                                    if (((Boolean) avbs.c.e()).booleanValue()) {
                                        return null;
                                    }
                                }
                            }
                        }
                        string.getClass();
                        return new avee(j2, i4, string);
                    }
                };
                avfcVar2.d = eieuVarA;
                avfcVar2.c = 1;
                Object objZ = z(uri, strArr, ehvvVarA, fdapVar, avfcVar2);
                if (objZ == obj2) {
                    return obj2;
                }
                obj = objZ;
                eieuVar = eieuVarA;
            } catch (Throwable th2) {
                th = th2;
                eieuVar = eieuVarA;
                throw th;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            eieuVar = avfcVar2.d;
            try {
                fctl.b(obj);
            } catch (Throwable th3) {
                th = th3;
                try {
                    throw th;
                } catch (Throwable th4) {
                    fczl.a(eieuVar, th);
                    throw th4;
                }
            }
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj3 : (List) obj) {
            Long lValueOf = Long.valueOf(((avee) obj3).a);
            Object arrayList = linkedHashMap.get(lValueOf);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(lValueOf, arrayList);
            }
            ((List) arrayList).add(obj3);
        }
        ArrayList arrayList2 = new ArrayList(linkedHashMap.size());
        Iterator it = linkedHashMap.entrySet().iterator();
        while (true) {
            String str = null;
            if (!it.hasNext()) {
                Map mapK = fcwa.k(arrayList2);
                fczl.a(eieuVar, null);
                return mapK;
            }
            Map.Entry entry = (Map.Entry) it.next();
            long jLongValue = ((Number) entry.getKey()).longValue();
            List list2 = (List) entry.getValue();
            Iterator it2 = list2.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    next = null;
                    break;
                }
                next = it2.next();
                if (((avee) next).b == 3) {
                    break;
                }
            }
            avee aveeVar = (avee) next;
            String str2 = aveeVar != null ? aveeVar.c : null;
            Iterator it3 = list2.iterator();
            while (true) {
                if (!it3.hasNext()) {
                    next2 = null;
                    break;
                }
                next2 = it3.next();
                if (((avee) next2).b == 1) {
                    break;
                }
            }
            avee aveeVar2 = (avee) next2;
            if (aveeVar2 != null) {
                str = aveeVar2.c;
            }
            arrayList2.add(new fcti(Long.valueOf(jLongValue), new avek(jLongValue, str2, str)));
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object v(List list, fcxy fcxyVar) throws Throwable {
        avfd avfdVar;
        Throwable th;
        eieu eieuVar;
        if (fcxyVar instanceof avfd) {
            avfdVar = (avfd) fcxyVar;
            int i2 = avfdVar.c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                avfdVar.c = i2 - Integer.MIN_VALUE;
            } else {
                avfdVar = new avfd(this, fcxyVar);
            }
        }
        avfd avfdVar2 = avfdVar;
        Object obj = avfdVar2.a;
        Object obj2 = fcyl.a;
        int i3 = avfdVar2.c;
        if (i3 == 0) {
            fctl.b(obj);
            eieu eieuVarA = eiiy.a("Cp2DataService#queryContactNames");
            try {
                Uri uri = ContactsContract.Data.CONTENT_URI;
                uri.getClass();
                String[] strArr = i;
                ehvw ehvwVarH = H();
                I(ehvwVarH, "raw_contact_id", list);
                ehvwVarH.b("AND mimetype = ?");
                ehvwVarH.c("vnd.android.cursor.item/name");
                ehvv ehvvVarA = ehvwVarH.a();
                fdap fdapVar = new fdap() { // from class: aveb
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdap
                    public final Object invoke(Object obj3) {
                        Cursor cursor = (Cursor) obj3;
                        String[] strArr2 = avgc.a;
                        cursor.getClass();
                        long j2 = cursor.getLong(0);
                        String string = cursor.getString(1);
                        String string2 = cursor.getString(2);
                        String string3 = cursor.getString(3);
                        if (string != null) {
                            return new avel(j2, string, string2, string3);
                        }
                        return null;
                    }
                };
                avfdVar2.d = eieuVarA;
                avfdVar2.c = 1;
                Object objZ = z(uri, strArr, ehvvVarA, fdapVar, avfdVar2);
                if (objZ == obj2) {
                    return obj2;
                }
                obj = objZ;
                eieuVar = eieuVarA;
            } catch (Throwable th2) {
                th = th2;
                eieuVar = eieuVarA;
                throw th;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            eieuVar = avfdVar2.d;
            try {
                fctl.b(obj);
            } catch (Throwable th3) {
                th = th3;
                try {
                    throw th;
                } catch (Throwable th4) {
                    fczl.a(eieuVar, th);
                    throw th4;
                }
            }
        }
        List<avel> list2 = (List) obj;
        ArrayList arrayList = new ArrayList(fcva.p(list2, 10));
        for (avel avelVar : list2) {
            arrayList.add(new fcti(Long.valueOf(avelVar.a), avelVar));
        }
        Map mapK = fcwa.k(arrayList);
        fczl.a(eieuVar, null);
        return mapK;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object w(List list, fcxy fcxyVar) throws Throwable {
        avfe avfeVar;
        Throwable th;
        eieu eieuVar;
        if (fcxyVar instanceof avfe) {
            avfeVar = (avfe) fcxyVar;
            int i2 = avfeVar.c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                avfeVar.c = i2 - Integer.MIN_VALUE;
            } else {
                avfeVar = new avfe(this, fcxyVar);
            }
        }
        avfe avfeVar2 = avfeVar;
        Object obj = avfeVar2.a;
        Object obj2 = fcyl.a;
        int i3 = avfeVar2.c;
        if (i3 != 0) {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            eieuVar = avfeVar2.d;
            try {
                fctl.b(obj);
                fczl.a(eieuVar, null);
                return obj;
            } catch (Throwable th2) {
                th = th2;
                try {
                    throw th;
                } catch (Throwable th3) {
                    fczl.a(eieuVar, th);
                    throw th3;
                }
            }
        }
        fctl.b(obj);
        eieu eieuVarA = eiiy.a("Cp2DataService#queryContactThirdPartyServices");
        try {
            Uri uri = ContactsContract.Data.CONTENT_URI;
            uri.getClass();
            String[] strArr = k;
            ehvw ehvwVar = new ehvw();
            I(ehvwVar, "contact_id", list);
            ehvwVar.b(" AND ");
            I(ehvwVar, "mimetype", l);
            ehvv ehvvVarA = ehvwVar.a();
            fdap fdapVar = new fdap() { // from class: avdt
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdap
                public final Object invoke(Object obj3) {
                    Cursor cursor = (Cursor) obj3;
                    String[] strArr2 = avgc.a;
                    cursor.getClass();
                    long j2 = cursor.getLong(cursor.getColumnIndexOrThrow("contact_id"));
                    long j3 = cursor.getLong(cursor.getColumnIndexOrThrow("_id"));
                    String string = cursor.getString(cursor.getColumnIndexOrThrow("mimetype"));
                    Long lValueOf = Long.valueOf(j2);
                    string.getClass();
                    return new fcti(lValueOf, new avgf(j3, string));
                }
            };
            avfeVar2.d = eieuVarA;
            avfeVar2.c = 1;
            Object objZ = z(uri, strArr, ehvvVarA, fdapVar, avfeVar2);
            if (objZ == obj2) {
                return obj2;
            }
            obj = objZ;
            eieuVar = eieuVarA;
            fczl.a(eieuVar, null);
            return obj;
        } catch (Throwable th4) {
            th = th4;
            eieuVar = eieuVarA;
            throw th;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Object x(ehvv ehvvVar, avef avefVar, fcxy fcxyVar) {
        return fdjy.a(new avfg(this, ehvvVar, avefVar, null), fcxyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r10v4, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object y(List list, Uri uri, boolean z, fcxy fcxyVar) throws Throwable {
        avfl avflVar;
        List arrayList;
        List list2;
        if (fcxyVar instanceof avfl) {
            avflVar = (avfl) fcxyVar;
            int i2 = avflVar.e;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                avflVar.e = i2 - Integer.MIN_VALUE;
            } else {
                avflVar = new avfl(this, fcxyVar);
            }
        }
        avfl avflVar2 = avflVar;
        Object objZ = avflVar2.c;
        Object obj = fcyl.a;
        int i3 = avflVar2.e;
        if (i3 == 0) {
            fctl.b(objZ);
            if (z) {
                arrayList = new ArrayList(fcva.p(list, 10));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    long jLongValue = ((Number) it.next()).longValue();
                    if (ContactsContract.Contacts.isEnterpriseContactId(jLongValue)) {
                        jLongValue -= 1000000000;
                    }
                    arrayList.add(new Long(jLongValue));
                }
            } else {
                arrayList = list;
            }
            ehvw ehvwVar = new ehvw();
            I(ehvwVar, "_id", arrayList);
            ehvv ehvvVarA = ehvwVar.a();
            fdap fdapVar = new fdap() { // from class: avdv
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdap
                public final Object invoke(Object obj2) {
                    Cursor cursor = (Cursor) obj2;
                    String[] strArr = avgc.a;
                    cursor.getClass();
                    return Long.valueOf(cursor.getLong(0));
                }
            };
            avflVar2.a = list;
            avflVar2.b = z;
            avflVar2.e = 1;
            objZ = z(uri, new String[]{"_id"}, ehvvVarA, fdapVar, avflVar2);
            list2 = list;
            if (objZ == obj) {
                return obj;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            z = avflVar2.b;
            Object obj2 = avflVar2.a;
            fctl.b(objZ);
            list2 = obj2;
        }
        List list3 = (List) objZ;
        if (!z) {
            return list3;
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj3 : list2) {
            if (list3.contains(new Long(((Number) obj3).longValue()))) {
                arrayList2.add(obj3);
            }
        }
        return arrayList2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object z(Uri uri, String[] strArr, ehvv ehvvVar, final fdap fdapVar, fcxy fcxyVar) throws Throwable {
        avfq avfqVar;
        if (fcxyVar instanceof avfq) {
            avfqVar = (avfq) fcxyVar;
            int i2 = avfqVar.c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                avfqVar.c = i2 - Integer.MIN_VALUE;
            } else {
                avfqVar = new avfq(this, fcxyVar);
            }
        }
        Object objC = avfqVar.a;
        fcyl fcylVar = fcyl.a;
        int i3 = avfqVar.c;
        if (i3 == 0) {
            fctl.b(objC);
            eopy eopyVarA = this.e.a(uri, strArr, ehvvVar, null);
            final fdat fdatVar = new fdat() { // from class: avec
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdat
                public final Object a(Object obj, Object obj2) {
                    Cursor cursor = (Cursor) obj2;
                    String[] strArr2 = avgc.a;
                    if (cursor == null || !cursor.moveToFirst()) {
                        return fcvo.a;
                    }
                    ArrayList arrayList = new ArrayList();
                    do {
                        Object objInvoke = fdapVar.invoke(cursor);
                        if (objInvoke != null) {
                            arrayList.add(objInvoke);
                        }
                    } while (cursor.moveToNext());
                    return arrayList;
                }
            };
            eoqt eoqtVarG = eopyVarA.e(new eopo() { // from class: aved
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.eopo
                public final Object a(eopt eoptVar, Object obj) {
                    String[] strArr2 = avgc.a;
                    return fdatVar.a(eoptVar, obj);
                }
            }, this.d).g();
            eoqtVarG.getClass();
            avfqVar.c = 1;
            objC = fdxs.c(eoqtVarG, avfqVar);
            if (objC == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objC);
        }
        objC.getClass();
        return objC;
    }
}
