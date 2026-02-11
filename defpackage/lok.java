/* Decompiled by CFR (replacing failed JADX output) */

/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  android.os.Handler
 *  android.os.Looper
 *  android.text.Spannable
 *  android.text.SpannableString
 *  android.text.Spanned
 */
import android.os.Handler;
import android.os.Looper;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.Spanned;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Set;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

public final class lok {
    private static final Object k = new Object();
    private static volatile lok l;
    public final ReadWriteLock a;
    public final Set b;
    public int c;
    public final Handler d;
    public final lod e;
    final loi f;
    public final boolean g;
    final boolean h;
    final int[] i;
    public final lof j;

    private lok(loe object) {
        block5: {
            css css2;
            Object object2 = new ReentrantReadWriteLock();
            this.a = object2;
            this.c = 3;
            this.g = ((loe)object).b;
            this.h = ((loe)object).c;
            this.i = ((loe)object).d;
            this.f = ((loe)object).a;
            this.j = ((loe)object).f;
            this.d = new Handler(Looper.getMainLooper());
            this.b = css2 = new css();
            object = ((loe)object).e;
            if (object != null && !object.isEmpty()) {
                css2.addAll(object);
            }
            this.e = object = new lod(this);
            object2.writeLock().lock();
            try {
                this.c = 0;
                object2.writeLock().unlock();
                if (this.a() != 0) break block5;
            }
            catch (Throwable throwable) {
                this.a.writeLock().unlock();
                throw throwable;
            }
            try {
                object2 = new loc((lod)object);
                ((lod)object).c.f.a((loj)object2);
                return;
            }
            catch (Throwable throwable) {
                ((lod)object).c.e(throwable);
            }
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static lok b() {
        Object object = k;
        synchronized (object) {
            boolean bl = l != null;
            lcg.d(bl, "EmojiCompat is not initialized. Please call EmojiCompat.init() first");
            return l;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void h(loe loe2) {
        if (l != null) return;
        Object object = k;
        synchronized (object) {
            lok lok2;
            if (l != null) return;
            l = lok2 = new lok(loe2);
            return;
        }
    }

    public final int a() {
        this.a.readLock().lock();
        try {
            int n = this.c;
            return n;
        }
        finally {
            this.a.readLock().unlock();
        }
    }

    public final CharSequence c(CharSequence charSequence) {
        int n = charSequence == null ? 0 : charSequence.length();
        return this.i(charSequence, n);
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    public final CharSequence d(CharSequence var1_1, int var2_2, int var3_3, int var4_4, int var5_5) {
        block39: {
            block32: {
                block37: {
                    block38: {
                        block31: {
                            block30: {
                                var6_6 = var2_2;
                                lcg.d(this.g(), "Not initialized yet");
                                lcg.h(var6_6, "start cannot be negative");
                                lcg.h(var3_3, "end cannot be negative");
                                lcg.h(var4_4, "maxEmojiCount cannot be negative");
                                var10_7 = var6_6 <= var3_3;
                                lcg.b(var10_7, "start should be <= than end");
                                var13_8 /* !! */  = null;
                                if (var1_1 == null) {
                                    return null;
                                }
                                var10_7 = var6_6 <= var1_1.length();
                                lcg.b(var10_7, "start should be < than charSequence length");
                                var10_7 = var3_3 <= var1_1.length();
                                lcg.b(var10_7, "end should be < than charSequence length");
                                if (var1_1.length() == 0 || var6_6 == var3_3) break block39;
                                var10_7 = var5_5 != 1 ? (var5_5 != 2 ? this.g : false) : true;
                                var12_9 /* !! */  = this.e;
                                var11_11 = var1_1 instanceof lpk;
                                var14_12 = var12_9 /* !! */ .a;
                                if (var11_11) {
                                    ((lpk)var1_1).a();
                                }
                                if (var11_11) ** GOTO lbl33
                                if (var1_1 instanceof Spannable) ** GOTO lbl33
                                var12_9 /* !! */  = var13_8 /* !! */ ;
                                if (!(var1_1 instanceof Spanned)) break block30;
                                var12_9 /* !! */  = var13_8 /* !! */ ;
                                if (((Spanned)var1_1).nextSpanTransition(var6_6 - 1, var3_3 + 1, lop.class) <= var3_3) {
                                    var12_9 /* !! */  = new SpannableString(var1_1);
                                }
                                break block30;
lbl33:
                                // 2 sources

                                var12_9 /* !! */  = (Spannable)var1_1;
                            }
                            var2_2 = var6_6;
                            var5_5 = var3_3;
                            if (var12_9 /* !! */  == null) break block31;
                            var15_13 = (lop[])var12_9 /* !! */ .getSpans(var6_6, var3_3, lop.class);
                            var2_2 = var6_6;
                            var5_5 = var3_3;
                            if (var15_13 == null) break block31;
                            var8_14 = ((lop[])var15_13).length;
                            var2_2 = var6_6;
                            var5_5 = var3_3;
                            if (var8_14 <= 0) break block31;
                            var7_15 = 0;
                            while (true) {
                                var2_2 = var6_6;
                                var5_5 = var3_3;
                                if (var7_15 >= var8_14) break;
                                var13_8 /* !! */  = var15_13[var7_15];
                                var5_5 = var12_9 /* !! */ .getSpanStart((Object)var13_8 /* !! */ );
                                var2_2 = var12_9 /* !! */ .getSpanEnd((Object)var13_8 /* !! */ );
                                if (var5_5 == var3_3) ** GOTO lbl60
                                var12_9 /* !! */ .removeSpan((Object)var13_8 /* !! */ );
lbl60:
                                // 2 sources

                                var6_6 = Math.min(var5_5, var6_6);
                                var3_3 = Math.max(var2_2, var3_3);
                                ++var7_15;
                                continue;
                                break;
                            }
                        }
                        if (var2_2 == var5_5) break block32;
                        if (var2_2 >= var1_1.length()) break block32;
                        var6_6 = var4_4;
                        if (var4_4 == 0x7FFFFFFF) ** GOTO lbl74
                        var6_6 = var4_4;
                        if (var12_9 /* !! */  == null) ** GOTO lbl74
                        var6_6 = var4_4 - ((lop[])var12_9 /* !! */ .getSpans(0, var12_9 /* !! */ .length(), lop.class)).length;
lbl74:
                        // 3 sources

                        var15_13 = new lon(var14_12.a.c, var14_12.b, var14_12.c);
                        var9_16 = Character.codePointAt(var1_1, var2_2);
                        var7_15 = 0;
                        var4_4 = var2_2;
                        block21: while (true) {
                            var8_14 = var4_4;
                            var3_3 = var9_16;
                            var2_2 = var4_4;
                            while (var2_2 < var5_5 && var7_15 < var6_6) {
                                block36: {
                                    block33: {
                                        block34: {
                                            block35: {
                                                var4_4 = var15_13.a(var3_3);
                                                if (var4_4 == 1) break block33;
                                                if (var4_4 == 2) break block34;
                                                if (var10_7) break block35;
                                                var4_4 = var2_2;
                                                var9_16 = var3_3;
                                                if (var14_12.d(var1_1, var8_14, var2_2, var15_13.c())) continue block21;
                                            }
                                            var13_8 /* !! */  = var12_9 /* !! */ ;
                                            if (var12_9 /* !! */  != null) ** GOTO lbl97
                                            var13_8 /* !! */  = new SpannableString(var1_1);
lbl97:
                                            // 2 sources

                                            loo.e((Spannable)var13_8 /* !! */ , var15_13.c(), var8_14, var2_2);
                                            ++var7_15;
                                            var4_4 = var2_2;
                                            var12_9 /* !! */  = var13_8 /* !! */ ;
                                            var9_16 = var3_3;
                                            continue block21;
                                        }
                                        var2_2 = var4_4 = var2_2 + Character.charCount(var3_3);
                                        if (var4_4 >= var5_5) continue;
                                        var3_3 = Character.codePointAt(var1_1, var4_4);
                                        var2_2 = var4_4;
                                        continue;
                                    }
                                    var8_14 += Character.charCount(Character.codePointAt(var1_1, var8_14));
                                    if (var8_14 >= var5_5) break block36;
                                    var3_3 = Character.codePointAt(var1_1, var8_14);
                                }
                                var2_2 = var8_14;
                            }
                            break;
                        }
                        var13_8 /* !! */  = var12_9 /* !! */ ;
                        try {
                            if (!var15_13.d()) break block37;
                            var13_8 /* !! */  = var12_9 /* !! */ ;
                            if (var7_15 >= var6_6) break block37;
                            if (var10_7) break block38;
                            var13_8 /* !! */  = var12_9 /* !! */ ;
                        }
                        catch (Throwable var12_10) {
                            if (var11_11) {
                                ((lpk)var1_1).b();
                            }
                            throw var12_10;
                        }
                        if (var14_12.d(var1_1, var8_14, var2_2, var15_13.b())) break block37;
                    }
                    var13_8 /* !! */  = var12_9 /* !! */ ;
                    if (var12_9 /* !! */  != null) ** GOTO lbl138
                    var13_8 /* !! */  = new SpannableString(var1_1);
lbl138:
                    // 2 sources

                    loo.e((Spannable)var13_8 /* !! */ , var15_13.b(), var8_14, var2_2);
                }
                var12_9 /* !! */  = var13_8 /* !! */ ;
                if (var13_8 /* !! */  == null) {
                    var12_9 /* !! */  = var1_1;
                }
                if (!var11_11) {
                    return var12_9 /* !! */ ;
                }
                ((lpk)var1_1).b();
                return var12_9 /* !! */ ;
            }
            if (var11_11) {
                ((lpk)var1_1).b();
                return var1_1;
            }
        }
        return var1_1;
    }

    final void e(Throwable throwable) {
        ArrayList arrayList = new ArrayList();
        this.a.writeLock().lock();
        this.c = 2;
        Set set = this.b;
        arrayList.addAll(set);
        set.clear();
        this.d.post((Runnable)new loh(arrayList, this.c, throwable));
        return;
        finally {
            this.a.writeLock().unlock();
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void f(log log2) {
        lcg.j(log2, "initCallback cannot be null");
        this.a.writeLock().lock();
        try {
            int n = this.c;
            if (n != 1 && n != 2) {
                this.b.add(log2);
                return;
            }
            Handler handler = this.d;
            lcg.j(log2, "initCallback cannot be null");
            loh loh2 = new loh(Arrays.asList(log2), n, null);
            handler.post((Runnable)loh2);
            return;
        }
        finally {
            this.a.writeLock().unlock();
        }
    }

    public final boolean g() {
        return this.a() == 1;
    }

    public final CharSequence i(CharSequence charSequence, int n) {
        return this.d(charSequence, 0, n, Integer.MAX_VALUE, 0);
    }
}
