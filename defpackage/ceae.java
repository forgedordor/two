/* Decompiled by CFR (replacing failed JADX output) */

/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  android.content.ContentResolver
 *  android.content.ContentUris
 *  android.content.ContentValues
 *  android.content.Context
 *  android.database.Cursor
 *  android.database.sqlite.SQLiteException
 *  android.net.Uri
 *  android.provider.Telephony$Mms$Draft
 *  android.provider.Telephony$Mms$Inbox
 *  android.provider.Telephony$Mms$Outbox
 *  android.provider.Telephony$Mms$Sent
 *  android.telephony.PhoneNumberUtils
 *  android.text.TextUtils
 *  android.util.SparseArray
 *  android.util.SparseIntArray
 */
import android.content.ContentResolver;
import android.content.ContentUris;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteException;
import android.net.Uri;
import android.provider.Telephony;
import android.telephony.PhoneNumberUtils;
import android.text.TextUtils;
import android.util.SparseArray;
import android.util.SparseIntArray;
import j$.time.Duration;
import j$.time.Instant;
import j$.util.Collection$_EL;
import j$.util.Objects;
import j$.util.Optional;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Map;

public final class ceae {
    public static final String[] a;
    public static final String[] b;
    public static final SparseIntArray c;
    public static final SparseIntArray d;
    public static final SparseIntArray e;
    public static final SparseIntArray f;
    public static final SparseIntArray g;
    private static final byte[] j;
    private static final int[] k;
    private static final cvw l;
    private static final SparseArray m;
    private static final SparseArray n;
    private static final SparseArray o;
    private static final SparseArray p;
    private static final SparseArray q;
    public final ContentResolver h;
    public final aipo i;
    private final Context r;
    private final cogw s;
    private final cmot t;
    private final cmvy u;
    private final fcsu v;
    private final fcsu w;
    private final fcsu x;

    static {
        cvw cvw2;
        j = new byte[0];
        k = new int[]{129, 130, 137, 151};
        a = new String[]{"_id", "msg_box", "thread_id", "retr_txt", "sub", "ct_l", "ct_t", "m_cls", "m_id", "resp_txt", "tr_id", "ct_cls", "d_rpt", "m_type", "v", "pri", "rr", "read_status", "rpt_a", "retr_st", "st", "date", "d_tm", "exp", "m_size", "sub_cs", "retr_txt_cs", "read", "seen"};
        b = new String[]{"_id", "chset", "cd", "cid", "cl", "ct", "fn", "name", "text"};
        l = cvw2 = new cvw();
        cvw2.put(Telephony.Mms.Inbox.CONTENT_URI, 1);
        cvw2.put(Telephony.Mms.Sent.CONTENT_URI, 2);
        cvw2.put(Telephony.Mms.Draft.CONTENT_URI, 3);
        cvw2.put(Telephony.Mms.Outbox.CONTENT_URI, 4);
        cvw2 = new SparseIntArray();
        c = cvw2;
        cvw2.put(150, 25);
        cvw2.put(154, 26);
        cvw2 = new SparseArray();
        m = cvw2;
        cvw2.put(150, "sub_cs");
        cvw2.put(154, "retr_txt_cs");
        cvw2 = new SparseIntArray();
        d = cvw2;
        cvw2.put(154, 3);
        cvw2.put(150, 4);
        cvw2 = new SparseArray();
        n = cvw2;
        cvw2.put(154, "retr_txt");
        cvw2.put(150, "sub");
        cvw2 = new SparseIntArray();
        e = cvw2;
        cvw2.put(131, 5);
        cvw2.put(132, 6);
        cvw2.put(138, 7);
        cvw2.put(139, 8);
        cvw2.put(147, 9);
        cvw2.put(152, 10);
        cvw2 = new SparseArray();
        o = cvw2;
        cvw2.put(131, "ct_l");
        cvw2.put(132, "ct_t");
        cvw2.put(138, "m_cls");
        cvw2.put(139, "m_id");
        cvw2.put(147, "resp_txt");
        cvw2.put(152, "tr_id");
        cvw2 = new SparseIntArray();
        f = cvw2;
        cvw2.put(186, 11);
        cvw2.put(134, 12);
        cvw2.put(140, 13);
        cvw2.put(141, 14);
        cvw2.put(143, 15);
        cvw2.put(144, 16);
        cvw2.put(155, 17);
        cvw2.put(145, 18);
        cvw2.put(153, 19);
        cvw2.put(149, 20);
        cvw2 = new SparseArray();
        p = cvw2;
        cvw2.put(186, "ct_cls");
        cvw2.put(134, "d_rpt");
        cvw2.put(140, "m_type");
        cvw2.put(141, "v");
        cvw2.put(143, "pri");
        cvw2.put(144, "rr");
        cvw2.put(155, "read_status");
        cvw2.put(145, "rpt_a");
        cvw2.put(153, "retr_st");
        cvw2.put(149, "st");
        cvw2 = new SparseIntArray();
        g = cvw2;
        cvw2.put(133, 21);
        cvw2.put(135, 22);
        cvw2.put(136, 23);
        cvw2.put(142, 24);
        cvw2 = new SparseArray();
        q = cvw2;
        cvw2.put(133, "date");
        cvw2.put(135, "d_tm");
        cvw2.put(136, "exp");
        cvw2.put(142, "m_size");
    }

    public ceae(Context context, aipo aipo2, cogw cogw2, cmot cmot2, cmvy cmvy2, fcsu fcsu2, fcsu fcsu3, fcsu fcsu4) {
        this.r = context;
        this.h = context.getContentResolver();
        this.i = aipo2;
        this.s = cogw2;
        this.t = cmot2;
        this.u = cmvy2;
        this.v = fcsu2;
        this.w = fcsu3;
        this.x = fcsu4;
    }

    public static Uri a(long l) {
        return Uri.parse((String)a.A(l, "content://mms/", "/part"));
    }

    public static String c(byte[] object) {
        try {
            object = new String((byte[])object, "iso-8859-1");
            return object;
        }
        catch (UnsupportedEncodingException unsupportedEncodingException) {
            cqca.h("Bugle", unsupportedEncodingException, "PduPersister: ISO_8859_1 must be supported!");
            return "";
        }
    }

    public static HashSet d(String string, Collection collection) {
        HashSet<String> hashSet = new HashSet<String>();
        for (String string2 : collection) {
            if (!TextUtils.isEmpty((CharSequence)string) && PhoneNumberUtils.compare((String)string2, (String)string) || hashSet.contains(string2)) continue;
            hashSet.add(string2);
        }
        if (collection.size() == hashSet.size() && string != null) {
            cqca.j("Bugle", "Did not remove self %s from mms", cqcv.b(string));
            return hashSet;
        }
        cqca.c("Bugle", "successfully removed self from mms");
        return hashSet;
    }

    public static byte[] e(Cursor cursor, int n) {
        if (!cursor.isNull(n)) {
            return ceae.f(cursor.getString(n));
        }
        return null;
    }

    public static byte[] f(String object) {
        try {
            object = ((String)object).getBytes("iso-8859-1");
            return object;
        }
        catch (UnsupportedEncodingException unsupportedEncodingException) {
            cqca.h("Bugle", unsupportedEncodingException, "PduPersister: ISO_8859_1 must be supported!");
            return new byte[0];
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Loose catch block
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static String h(Context context, Uri object) {
        Context context2;
        String string;
        block7: {
            string = object.getScheme();
            if (string == null) return object.getPath();
            if (string.isEmpty()) return object.getPath();
            if (string.equals("file")) {
                return object.getPath();
            }
            if (string.equals("http")) {
                return object.toString();
            }
            if (!string.equals("content")) throw new IllegalArgumentException("Given Uri scheme is not supported");
            context2 = null;
            string = null;
            try {
                context = context.getContentResolver().query(object, new String[]{"_data"}, null, null, null);
                if (context == null) break block7;
                string = context;
                context2 = context;
                if (context.getCount() == 0) break block7;
                string = context;
                context2 = context;
                if (!context.moveToFirst()) break block7;
                string = context;
                context2 = context;
                object = context.getString(context.getColumnIndexOrThrow("_data"));
            }
            catch (SQLiteException sQLiteException) {
                string = context2;
                string = context2;
                object = new IllegalArgumentException("Given Uri is not formatted in a way so that it can be found in media store.", sQLiteException);
                string = context2;
                throw object;
            }
            context.close();
            return object;
        }
        string = context;
        context2 = context;
        {
            string = context;
            context2 = context;
            object = new IllegalArgumentException("Given Uri could not be found in media store");
            string = context;
            context2 = context;
            throw object;
        }
        catch (Throwable throwable2222222) {}
        if (string == null) throw throwable2222222;
        string.close();
        throw throwable2222222;
    }

    private static String i(lt lt2) {
        if (lt2.n() == null) {
            return null;
        }
        return ceae.c(lt2.n());
    }

    private static void j(OutputStream outputStream, InputStream inputStream) {
        if (outputStream != null) {
            try {
                outputStream.close();
            }
            catch (IOException iOException) {
                cqca.h("Bugle", iOException, "PduPersister: IOException while closing: ".concat(outputStream.toString()));
            }
        }
        if (inputStream != null) {
            try {
                inputStream.close();
            }
            catch (IOException iOException) {
                cqca.h("Bugle", iOException, "IOException while closing: ".concat(inputStream.toString()));
            }
        }
    }

    private final void k(int n, HashSet hashSet, SparseArray lgArray) {
        if ((lgArray = (lg[])lgArray.get(n)) != null) {
            for (n = 0; n < lgArray.length; ++n) {
                Object object = lgArray[n];
                if (object == null || hashSet.contains(object = this.u.e(((lg)object).b()))) continue;
                hashSet.add(object);
            }
        }
    }

    private final void l(String string, long l, long l2) {
        cmte cmte2 = (cmte)this.v.b();
        Object object = this.s;
        object = Duration.between(Instant.ofEpochMilli(l2), ((cogw)object).f());
        object.getClass();
        auvh.h(auvw.i(cmte2.b, new cmtd(cmte2, string, l, (Duration)object, null)));
    }

    /*
     * Exception decompiling
     */
    private final void m(lt var1_1, Uri var2_16, String var3_57, Map var4_58) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Back jump on a try block [egrp 54[TRYBLOCK] [228 : 2214->2229)] java.lang.Throwable
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.insertExceptionBlocks(Op02WithProcessedDataAndRefs.java:2283)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:415)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doClass(Driver.java:84)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:78)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    /*
     * Exception decompiling
     */
    private final void n(cean var1_1, String var2_2) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Back jump on a try block [egrp 7[TRYBLOCK] [21 : 160->179)] java.lang.Throwable
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.insertExceptionBlocks(Op02WithProcessedDataAndRefs.java:2283)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:415)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doClass(Driver.java:84)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:78)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    private final void o(InputStream inputStream, boolean bl, OutputStream outputStream, cean cean2, String string) {
        int n2;
        byte[] byArray = new byte[8192];
        while ((n2 = inputStream.read(byArray)) != -1) {
            if (!bl) {
                outputStream.write(byArray, 0, n2);
                continue;
            }
            byte[] byArray2 = cean2.b(byArray, n2);
            if (byArray2 != null) {
                long l = this.s.f().toEpochMilli();
                n2 = byArray2.length;
                outputStream.write(byArray2, 0, n2);
                this.l(string, n2, l);
                continue;
            }
            throw new lj("Error converting drm data.");
        }
    }

    private final void p(String string, long l, int n2) {
        cmte cmte2 = (cmte)this.v.b();
        auvh.h(auvw.i(cmte2.b, new cmtb(cmte2, string, l, n2, null)));
    }

    /*
     * WARNING - void declaration
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final Uri b(lt object, long l, Map map) {
        eieu eieu2 = eiiy.k("PduPersister.persistPart");
        try {
            Object object2;
            Object object3;
            Uri uri = ceae.a(l);
            ContentValues contentValues = new ContentValues(8);
            int n2 = ((lt)object).a();
            Object object4 = ceae.i((lt)object);
            if (n2 != 0) {
                contentValues.put("chset", Integer.valueOf(n2));
            } else if (Objects.equals(object4, "text/plain")) {
                contentValues.put("chset", Integer.valueOf(106));
            }
            Object object5 = ((lt)object).f;
            boolean bl = cqca.q("Bugle", 2);
            if (bl) {
                object3 = String.valueOf(uri);
                object2 = new StringBuilder("PduPersister.persistPart part: ");
                ((StringBuilder)object2).append((String)object3);
                ((StringBuilder)object2).append(" contentType: ");
                ((StringBuilder)object2).append((String)object4);
                cqca.l("Bugle", ((StringBuilder)object2).toString());
            }
            if (object4 != null) {
                void var9_11;
                block27: {
                    object2 = object4;
                    if ("image/jpg".equals(object4)) {
                        object2 = "image/jpeg";
                    }
                    object4 = object2;
                    if ("text/plain".equals(object2)) {
                        object4 = object2;
                        if (object5 != null) {
                            object3 = new lg(n2, (evqs)object5);
                            object4 = object2;
                            if (((lg)object3).b().startsWith("BEGIN:VCARD")) {
                                object2 = "text/x-vCard";
                                ((lt)object).h("text/x-vCard".getBytes());
                                object4 = object2;
                                if (cqca.q("Bugle", 3)) {
                                    object5 = String.valueOf(uri);
                                    object4 = new StringBuilder("PduPersister.persistPart part: ");
                                    ((StringBuilder)object4).append((String)object5);
                                    ((StringBuilder)object4).append(" contentType: text/x-vCard changing to vcard");
                                    cqca.c("Bugle", ((StringBuilder)object4).toString());
                                    object4 = object2;
                                }
                            }
                        }
                    }
                    contentValues.put("ct", (String)object4);
                    if ("application/smil".equals(object4)) {
                        contentValues.put("seq", Integer.valueOf(-1));
                    }
                    if ((object2 = (Object)((lt)object).o()) != null) {
                        object5 = new String((byte[])object2);
                        contentValues.put("fn", (String)object5);
                    }
                    if ((object5 = (Object)((lt)object).p()) != null) {
                        object2 = new String((byte[])object5);
                        contentValues.put("name", (String)object2);
                    }
                    if ((object2 = (Object)((byte[])((lt)object).d.get(197))) != null) {
                        contentValues.put("cd", ceae.c((byte[])object2));
                    }
                    if ((object2 = (Object)((lt)object).l()) != null) {
                        contentValues.put("cid", ceae.c((byte[])object2));
                    }
                    if ((object2 = (Object)((lt)object).m()) != null) {
                        contentValues.put("cl", ceae.c((byte[])object2));
                    }
                    try {
                        object5 = this.i.b("Bugle.Telephony.Insert.Part.Latency");
                        object2 = cdzz.d(this.h, uri, contentValues);
                    }
                    catch (IllegalStateException illegalStateException) {
                        object2 = null;
                        break block27;
                    }
                    try {
                        object5.c();
                    }
                    catch (IllegalStateException illegalStateException) {}
                }
                cqca.h("Bugle", (Throwable)var9_11, "SqliteWrapper.insert threw: ");
                if (object2 != null) {
                    this.m((lt)object, (Uri)object2, (String)object4, map);
                    ((lt)object).e = object2;
                    return object2;
                }
                object = new lj("Failed to persist part, return null.");
                throw object;
            }
            object = new lj("MIME type of the part must be set.");
            throw object;
        }
        finally {
            eieu2.close();
        }
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    public final Uri g(lh var1_1, Uri var2_2, int var3_3, String var4_4, long var5_5, Map var7_6) {
        block55: {
            block62: {
                block61: {
                    block59: {
                        block60: {
                            block58: {
                                block56: {
                                    block57: {
                                        if (var2_2 == null) break block55;
                                        var15_7 = -1L;
                                        try {
                                            var13_8 = ContentUris.parseId((Uri)var2_2);
                                        }
                                        catch (NumberFormatException var20_9) {
                                            var13_8 = -1L;
                                        }
                                        var10_11 = var13_8 != -1L;
                                        if (!var10_11 && ceae.l.get(var2_2) == null) {
                                            throw new lj("Bad destination, must be one of content://mms/inbox, content://mms/sent, content://mms/drafts, content://mms/outbox, content://mms/temp.");
                                        }
                                        var27_12 = var1_1.a;
                                        var25_13 = new ContentValues();
                                        var25_13.put("seen", Integer.valueOf(1));
                                        var20_10 = ceae.n;
                                        var8_14 = var20_10.size();
                                        while (--var8_14 >= 0) {
                                            var9_15 /* !! */  = var20_10.keyAt(var8_14);
                                            var21_16 = var27_12.c(var9_15 /* !! */ );
                                            if (var21_16 == null) continue;
                                            var22_17 = (String)ceae.m.get(var9_15 /* !! */ );
                                            var25_13.put((String)var20_10.valueAt(var8_14), ceae.c(var21_16.e()));
                                            var25_13.put((String)var22_17, Integer.valueOf(var21_16.a));
                                        }
                                        var28_18 = ceae.o;
                                        var8_14 = var28_18.size();
                                        while ((var9_15 /* !! */  = var8_14 - 1) >= 0) {
                                            var20_10 = var27_12.k(var28_18.keyAt(var9_15 /* !! */ ));
                                            var8_14 = var9_15 /* !! */ ;
                                            if (var20_10 == null) continue;
                                            var25_13.put((String)var28_18.valueAt(var9_15 /* !! */ ), ceae.c((byte[])var20_10));
                                            var8_14 = var9_15 /* !! */ ;
                                        }
                                        var20_10 = ceae.p;
                                        var8_14 = var20_10.size();
                                        while ((var9_15 /* !! */  = var8_14 - 1) >= 0) {
                                            var11_19 = var27_12.a(var20_10.keyAt(var9_15 /* !! */ ));
                                            var8_14 = var9_15 /* !! */ ;
                                            if (var11_19 == 0) continue;
                                            var25_13.put((String)var20_10.valueAt(var9_15 /* !! */ ), Integer.valueOf(var11_19));
                                            var8_14 = var9_15 /* !! */ ;
                                        }
                                        var20_10 = ceae.q;
                                        var8_14 = var20_10.size();
                                        while ((var9_15 /* !! */  = var8_14 - 1) >= 0) {
                                            var17_20 = var27_12.b(var20_10.keyAt(var9_15 /* !! */ ));
                                            var8_14 = var9_15 /* !! */ ;
                                            if (var17_20 == var15_7) continue;
                                            var25_13.put((String)var20_10.valueAt(var9_15 /* !! */ ), Long.valueOf(var17_20));
                                            var8_14 = var9_15 /* !! */ ;
                                        }
                                        var24_21 = new SparseArray(4);
                                        var20_10 = ceae.k;
                                        for (var8_14 = 0; var8_14 < 4; ++var8_14) {
                                            var9_15 /* !! */  = (int)var20_10[var8_14];
                                            var21_16 = var9_15 /* !! */  == 137 ? ((var21_16 = var27_12.c(137)) != null ? new lg[]{var21_16} : null) : var27_12.l(var9_15 /* !! */ );
                                            var24_21.put(var9_15 /* !! */ , var21_16);
                                        }
                                        var26_22 = new HashSet();
                                        var8_14 = var9_15 /* !! */  = var1_1.a();
                                        if (var9_15 /* !! */  == 130) break block56;
                                        var8_14 = var9_15 /* !! */ ;
                                        if (var9_15 /* !! */  == 132) break block56;
                                        if (var9_15 /* !! */  == 128) break block57;
                                        var4_4 = var20_10;
                                        break block58;
                                    }
                                    var8_14 = 128;
                                }
                                if (var8_14 != 128) {
                                    if (var8_14 != 130 && var8_14 != 132) {
                                        var4_4 = var20_10;
                                    } else {
                                        this.k(137, (HashSet)var26_22, var24_21);
                                        if (var8_14 == 132) {
                                            cqca.n("Bugle", "PduPersister.persist new behavior of to/cc.");
                                            var22_17 = new ArrayList<E>();
                                            var21_16 = (lg[])var24_21.get(151);
                                            if (var21_16 != null) {
                                                Collections.addAll(var22_17, var21_16);
                                            }
                                            if ((var21_16 = (lg[])var24_21.get(130)) != null) {
                                                Collections.addAll(var22_17, var21_16);
                                            }
                                            var29_23 = new HashSet<Object>();
                                            var9_15 /* !! */  = var22_17.size();
                                            var21_16 = var4_4;
                                            for (var8_14 = 0; var8_14 < var9_15 /* !! */ ; ++var8_14) {
                                                var23_24 = ((lg)var22_17.get(var8_14)).b();
                                                if (TextUtils.isEmpty((CharSequence)var23_24) || TextUtils.isEmpty((CharSequence)(var23_24 = this.u.e((String)var23_24)))) continue;
                                                if (TextUtils.isEmpty((CharSequence)var21_16)) {
                                                    var21_16 = var23_24;
                                                }
                                                if (PhoneNumberUtils.compare((String)var23_24, (String)var21_16)) {
                                                    var4_4 = var23_24;
                                                    continue;
                                                }
                                                var29_23.add(var23_24);
                                            }
                                            var21_16 = new ceaa((String)var4_4, ekhx.o(var29_23));
                                            var4_4 = var21_16.b;
                                            var26_22.addAll(var4_4);
                                            var24_21.put(151, (Object)new lg[0]);
                                            var24_21.put(130, (Object)new lg[0]);
                                            var21_16 = var21_16.a;
                                            if (!TextUtils.isEmpty((CharSequence)var21_16)) {
                                                var24_21.put(151, (Object)new lg[]{new lg((String)var21_16)});
                                            }
                                            var24_21.put(130, (Object)((lg[])Collection$_EL.stream((Collection)var4_4).map(new ceab()).toArray(new ceac())));
                                            var4_4 = var21_16 = (Object)var27_12.k(152);
                                            if (var21_16 == null) {
                                                var4_4 = ceae.j;
                                            }
                                            if (((Boolean)((cczi)chxx.a.get()).e()).booleanValue()) {
                                                var21_16 = new String((byte[])var4_4, StandardCharsets.US_ASCII);
                                                var22_17 = Optional.empty();
                                                var23_24 = chxx.c((String)var21_16);
                                                if (var23_24 == null) {
                                                    var4_4 = "";
                                                } else {
                                                    var4_4 = var21_16;
                                                    if (((chul)var23_24).d.isPresent()) {
                                                        var4_4 = chxx.e((String)var21_16, "", (Optional)var22_17);
                                                    }
                                                }
                                                var25_13.put((String)var28_18.get(152), (String)var4_4);
                                                var27_12.j(var4_4.getBytes(StandardCharsets.US_ASCII), 152);
                                            } else {
                                                var21_16 = (chus)chut.a.createBuilder();
                                                var22_17 = (chuu)chuv.a.createBuilder();
                                                var4_4 = evqs.x((byte[])var4_4);
                                                var22_17.copyOnWrite();
                                                ((chuv)var22_17.instance).c = var4_4;
                                                var21_16.copyOnWrite();
                                                var4_4 = (chut)var21_16.instance;
                                                var22_17 = (chuv)var22_17.build();
                                                var22_17.getClass();
                                                var4_4.d = var22_17;
                                                var4_4.c = 3;
                                                var27_12.j(chxx.h((chut)var21_16.build()).getBytes(StandardCharsets.US_ASCII), 152);
                                            }
                                            var4_4 = var20_10;
                                        } else {
                                            var23_24 = (lg[])var24_21.get(151);
                                            var22_17 = (Uri)var24_21.get(130);
                                            var21_16 = new ArrayList<E>();
                                            if (var23_24 != null) {
                                                for (var8_14 = 0; var8_14 < ((lg[])var23_24).length; ++var8_14) {
                                                    var27_12 = var23_24[var8_14];
                                                    if (var27_12 == null) continue;
                                                    var21_16.add(this.u.e(var27_12.b()));
                                                }
                                            }
                                            if (var22_17 != null) {
                                                for (var8_14 = 0; var8_14 < ((lg[])var22_17).length; ++var8_14) {
                                                    var23_24 = var22_17[var8_14];
                                                    if (var23_24 == null) continue;
                                                    var21_16.add(this.u.e(var23_24.b()));
                                                }
                                            }
                                            if (TextUtils.isEmpty((CharSequence)var4_4) && var21_16.size() == 1) {
                                                var4_4 = (String)var21_16.get(0);
                                            }
                                            var26_22.addAll(ceae.d((String)var4_4, (Collection)var21_16));
                                            var4_4 = var20_10;
                                        }
                                    }
                                } else {
                                    var4_4 = var20_10;
                                    this.k(151, (HashSet)var26_22, var24_21);
                                }
                                if (var5_5 != var15_7) ** GOTO lbl169
                                if (!var26_22.isEmpty()) {
                                    var5_5 = this.t.h(cmmo.a, (Collection)var26_22);
                                } else {
                                    var5_5 = var15_7;
lbl169:
                                    // 2 sources

                                    if (var26_22.isEmpty()) {
                                        cqca.n("Bugle", a.u(var5_5, "PduPersister.persist No recipients; persisting PDU to thread: "));
                                    } else {
                                        cqca.n("Bugle", a.u(var5_5, "PduPersister.persist persisting PDU to given thread: "));
                                    }
                                }
                                var25_13.put("thread_id", Long.valueOf(var5_5));
                            }
                            var8_14 = 0;
                            var5_5 = this.s.f().toEpochMilli();
                            var9_15 /* !! */  = ekgb.d;
                            var19_25 = var1_1 instanceof lk;
                            var20_10 = ekoe.a;
                            if (var19_25) {
                                var1_1 = (lk)var1_1;
                                var20_10 = var1_1.b;
                                if (var20_10 != null) {
                                    var9_15 /* !! */  = var20_10.a();
                                    if (var9_15 /* !! */  <= 2 && (!(var1_1 instanceof lx) || (var21_16 = (Object)((lx)var1_1).j()) == null || var9_15 /* !! */  != 0 || "text/plain".equals(ceae.c((byte[])var21_16)))) {
                                        for (var8_14 = 0; var8_14 < var9_15 /* !! */ ; ++var8_14) {
                                            var21_16 = ceae.i(var20_10.b(var8_14));
                                            if (var21_16 == null || "application/smil".equals(var21_16) || "text/plain".equals(var21_16)) continue;
                                            var8_14 = 0;
                                            break;
                                        }
                                    }
                                } else {
                                    var8_14 = 1;
                                }
                                var20_10 = new ekfw();
                                var1_1 = var1_1.b;
                                var9_15 /* !! */  = var8_14;
                                if (var1_1 != null) {
                                    var11_19 = var1_1.a();
                                    if (cqca.q("Bugle", 2)) {
                                        cqca.l("Bugle", a.g(var11_19, "PduPersister.persist partsNum: "));
                                    }
                                    var12_26 = 0;
                                    while (true) {
                                        var9_15 /* !! */  = var8_14;
                                        if (var12_26 >= var11_19) break;
                                        var23_24 = var1_1.b(var12_26);
                                        var21_16 = ceae.i((lt)var23_24);
                                        var22_17 = var23_24.e;
                                        var26_22 = this.b((lt)var23_24, var5_5, null);
                                        var20_10.h(var26_22);
                                        if (var7_6 != null && !"application/smil".equals(ceae.i((lt)var23_24)) && var22_17 != null) {
                                            var7_6.put(var22_17, var26_22);
                                        }
                                        if (cqca.q("Bugle", 2)) {
                                            var22_17 = new StringBuilder("PduPersister.persist part: ");
                                            var22_17.append(var12_26);
                                            var22_17.append(" contentType: ");
                                            var22_17.append((String)var21_16);
                                            cqca.l("Bugle", var22_17.toString());
                                        }
                                        ++var12_26;
                                    }
                                }
                                var7_6 = var20_10.g();
                                var8_14 = var9_15 /* !! */ ;
                            } else {
                                var8_14 = 1;
                                var7_6 = var20_10;
                            }
                            var25_13.put("text_only", Integer.valueOf(var8_14));
                            var25_13.put("sub_id", Integer.valueOf(var3_3));
                            if (!var10_11) break block59;
                            var20_10 = this.i;
                            var1_1 = this.h;
                            var20_10 = var20_10.b("Bugle.Telephony.Update.Mms.All.Latency");
                            var3_3 = cdzz.b((ContentResolver)var1_1, var2_2, var25_13, null, null);
                            var20_10.c();
                            if (var3_3 < 0) break block60;
                            var1_1 = var2_2;
                            break block61;
                        }
                        throw new lj("persist() update failed: return null.");
                    }
                    var20_10 = this.i;
                    var1_1 = this.h;
                    var20_10 = var20_10.b("Bugle.Telephony.Insert.Mms.Latency");
                    var1_1 = cdzz.d((ContentResolver)var1_1, var2_2, var25_13);
                    var20_10.c();
                    if (var1_1 == null) break block62;
                    var13_8 = ContentUris.parseId((Uri)var1_1);
                }
                var21_16 = new ContentValues(1);
                var21_16.put("mid", Long.valueOf(var13_8));
                var8_14 = ((ekoe)var7_6).c;
                for (var3_3 = 0; var3_3 < var8_14; ++var3_3) {
                    var20_10 = (Uri)var7_6.get(var3_3);
                    var23_24 = this.i;
                    var22_17 = this.h;
                    var23_24 = var23_24.b("Bugle.Telephony.Update.Field.Latency");
                    var9_15 /* !! */  = cdzz.b((ContentResolver)var22_17, (Uri)var20_10, (ContentValues)var21_16, null, null);
                    var23_24.c();
                    if (var9_15 /* !! */  >= 0) continue;
                    cqca.n("Bugle", "PduPersister: failed to update ".concat(String.valueOf(String.valueOf(var20_10))));
                }
                if (!var10_11) {
                    var2_2 = var2_2.toString();
                    var1_1 = new StringBuilder();
                    var1_1.append((String)var2_2);
                    var1_1.append("/");
                    var1_1.append(var13_8);
                    var1_1 = Uri.parse((String)var1_1.toString());
                }
                for (var3_3 = 0; var3_3 < 4; ++var3_3) {
                    var9_15 /* !! */  = (int)var4_4[var3_3];
                    var7_6 = (lg[])var24_21.get(var9_15 /* !! */ );
                    if (var7_6 == null) continue;
                    var2_2 = new ContentValues(3);
                    for (var8_14 = 0; var8_14 < var7_6.length; ++var8_14) {
                        var20_10 = var7_6[var8_14];
                        var2_2.clear();
                        var2_2.put("address", ceae.c(var20_10.e()));
                        var2_2.put("charset", Integer.valueOf(var20_10.a));
                        var2_2.put("type", Integer.valueOf(var9_15 /* !! */ ));
                        var20_10 = Uri.parse((String)a.A(var13_8, "content://mms/", "/addr"));
                        var22_17 = this.i;
                        var21_16 = this.h;
                        var22_17 = var22_17.b("Bugle.Telephony.Insert.Address.Latency");
                        var21_16 = cdzz.d((ContentResolver)var21_16, (Uri)var20_10, (ContentValues)var2_2);
                        var22_17.c();
                        if (var21_16 != null) {
                            continue;
                        }
                        throw new lj("failed to insert ".concat(String.valueOf(String.valueOf(var20_10))));
                    }
                }
                return var1_1;
            }
            throw new lj("persist() insert failed: return null.");
        }
        throw new lj("Uri may not be null.");
    }
}
