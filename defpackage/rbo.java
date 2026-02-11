package defpackage;

import android.content.ContentResolver;
import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.ParcelFileDescriptor;
import android.os.Trace;
import com.bumptech.glide.load.data.ParcelFileDescriptorRewinder;
import java.io.File;
import java.io.InputStream;
import java.net.URL;
import java.nio.ByteBuffer;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes.dex */
final class rbo implements rvc {
    final /* synthetic */ raw a;
    final /* synthetic */ List b;
    final /* synthetic */ rso c;
    private boolean d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public rbo(raw rawVar, List list, rso rsoVar) {
        this.a = rawVar;
        this.b = list;
        this.c = rsoVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0088 A[Catch: all -> 0x0413, TRY_ENTER, TryCatch #1 {all -> 0x0413, blocks: (B:9:0x0050, B:19:0x0092, B:25:0x00c9, B:30:0x0120, B:33:0x021c, B:37:0x033a, B:18:0x0088), top: B:50:0x0050 }] */
    @Override // defpackage.rvc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final /* bridge */ /* synthetic */ Object a() throws Throwable {
        boolean z;
        rez rpcVar;
        rez rnuVar;
        String str;
        rqp rqpVar;
        Context context;
        rbo rboVar = this;
        if (rboVar.d) {
            throw new IllegalStateException("Recursive Registry initialization! In your AppGlideModule and LibraryGlideModules, Make sure you're using the provided Registry rather calling glide.getRegistry()!");
        }
        plm.a("Glide registry");
        rboVar.d = true;
        try {
            raw rawVar = rboVar.a;
            List list = rboVar.b;
            rso rsoVar = rboVar.c;
            rii riiVar = rawVar.a;
            rig rigVar = rawVar.d;
            rbc rbcVar = rawVar.c;
            Context applicationContext = rbcVar.getApplicationContext();
            rbe rbeVar = rbcVar.g;
            rbn rbnVar = new rbn();
            rbnVar.k(new rod());
            if (Build.VERSION.SDK_INT >= 27) {
                rbnVar.k(new ror());
            }
            Resources resources = applicationContext.getResources();
            List listB = rbnVar.b();
            rqp rqpVar2 = new rqp(applicationContext, listB, riiVar, rigVar);
            try {
                rpy rpyVar = new rpy(riiVar, new rpw());
                ron ronVar = new ron(rbnVar.b(), resources.getDisplayMetrics(), riiVar, rigVar);
                if (Build.VERSION.SDK_INT >= 28) {
                    try {
                        if (rbeVar.a(raz.class)) {
                            rpcVar = new rpc();
                            rnuVar = new rnu();
                        } else {
                            rnuVar = new rnt(ronVar);
                            rpcVar = new rpk(ronVar, rigVar);
                        }
                    } catch (Throwable th) {
                        th = th;
                        z = false;
                        rboVar = this;
                        rboVar.d = z;
                        Trace.endSection();
                        throw th;
                    }
                }
                if (Build.VERSION.SDK_INT >= 28) {
                    rqpVar = rqpVar2;
                    str = "BitmapDrawable";
                    rbnVar.h("Animation", InputStream.class, Drawable.class, new rqe(new rqf(listB, rigVar)));
                    rbnVar.h("Animation", ByteBuffer.class, Drawable.class, new rqd(new rqf(listB, rigVar)));
                } else {
                    str = "BitmapDrawable";
                    rqpVar = rqpVar2;
                }
                rqk rqkVar = new rqk(applicationContext);
                rnp rnpVar = new rnp(rigVar);
                rrd rrdVar = new rrd();
                rrg rrgVar = new rrg();
                ContentResolver contentResolver = applicationContext.getContentResolver();
                rbnVar.d(ByteBuffer.class, new rkg());
                rbnVar.d(InputStream.class, new rmh(rigVar));
                rbnVar.h("Bitmap", ByteBuffer.class, Bitmap.class, rnuVar);
                rbnVar.h("Bitmap", InputStream.class, Bitmap.class, rpcVar);
                if (ParcelFileDescriptorRewinder.d()) {
                    context = applicationContext;
                    rbnVar.h("Bitmap", ParcelFileDescriptor.class, Bitmap.class, new rpe(ronVar));
                } else {
                    context = applicationContext;
                }
                rbnVar.h("Bitmap", AssetFileDescriptor.class, Bitmap.class, new rpy(riiVar, new rps()));
                rbnVar.h("Bitmap", ParcelFileDescriptor.class, Bitmap.class, rpyVar);
                rmm rmmVar = rmm.a;
                rbnVar.g(Bitmap.class, Bitmap.class, rmmVar);
                rbnVar.h("Bitmap", Bitmap.class, Bitmap.class, new rpo());
                rbnVar.e(Bitmap.class, rnpVar);
                rnn rnnVar = new rnn(resources, rnuVar);
                String str2 = str;
                rbnVar.h(str2, ByteBuffer.class, BitmapDrawable.class, rnnVar);
                rbnVar.h(str2, InputStream.class, BitmapDrawable.class, new rnn(resources, rpcVar));
                rbnVar.h(str2, ParcelFileDescriptor.class, BitmapDrawable.class, new rnn(resources, rpyVar));
                rbnVar.e(BitmapDrawable.class, new rno(riiVar, rnpVar));
                rqp rqpVar3 = rqpVar;
                rbnVar.h("Animation", InputStream.class, rqs.class, new rrc(listB, rqpVar3, rigVar));
                rbnVar.h("Animation", ByteBuffer.class, rqs.class, rqpVar3);
                rbnVar.e(rqs.class, new rqt());
                rbnVar.g(rcg.class, rcg.class, rmmVar);
                rbnVar.h("Bitmap", rcg.class, Bitmap.class, new rra(riiVar));
                rbnVar.f(Uri.class, Drawable.class, rqkVar);
                rbnVar.f(Uri.class, Bitmap.class, new rph(rqkVar, riiVar));
                rbnVar.l(new rpz());
                rbnVar.g(File.class, ByteBuffer.class, new rki());
                rbnVar.g(File.class, InputStream.class, new rla());
                rbnVar.f(File.class, File.class, new rqm());
                rbnVar.g(File.class, ParcelFileDescriptor.class, new rkw());
                rbnVar.g(File.class, File.class, rmmVar);
                rbnVar.l(new rfq(rigVar));
                if (ParcelFileDescriptorRewinder.d()) {
                    rbnVar.l(new rft());
                }
                Context context2 = context;
                rkq rkqVar = new rkq(context2);
                rko rkoVar = new rko(context2);
                rkp rkpVar = new rkp(context2);
                rbnVar.g(Integer.TYPE, InputStream.class, rkqVar);
                rbnVar.g(Integer.class, InputStream.class, rkqVar);
                rbnVar.g(Integer.TYPE, AssetFileDescriptor.class, rkoVar);
                rbnVar.g(Integer.class, AssetFileDescriptor.class, rkoVar);
                rbnVar.g(Integer.TYPE, Drawable.class, rkpVar);
                rbnVar.g(Integer.class, Drawable.class, rkpVar);
                rbnVar.g(Uri.class, InputStream.class, new rmf(context2));
                rbnVar.g(Uri.class, AssetFileDescriptor.class, new rme(context2));
                rmc rmcVar = new rmc(resources);
                rma rmaVar = new rma(resources);
                rmb rmbVar = new rmb(resources);
                rbnVar.g(Integer.class, Uri.class, rmcVar);
                rbnVar.g(Integer.TYPE, Uri.class, rmcVar);
                rbnVar.g(Integer.class, AssetFileDescriptor.class, rmaVar);
                rbnVar.g(Integer.TYPE, AssetFileDescriptor.class, rmaVar);
                rbnVar.g(Integer.class, InputStream.class, rmbVar);
                rbnVar.g(Integer.TYPE, InputStream.class, rmbVar);
                rbnVar.g(String.class, InputStream.class, new rkm());
                rbnVar.g(Uri.class, InputStream.class, new rkm());
                rbnVar.g(String.class, InputStream.class, new rmk());
                rbnVar.g(String.class, ParcelFileDescriptor.class, new rmj());
                rbnVar.g(String.class, AssetFileDescriptor.class, new rmi());
                rbnVar.g(Uri.class, InputStream.class, new rjx(context2.getAssets()));
                rbnVar.g(Uri.class, AssetFileDescriptor.class, new rjw(context2.getAssets()));
                rbnVar.g(Uri.class, InputStream.class, new rmy(context2));
                rbnVar.g(Uri.class, InputStream.class, new rna(context2));
                if (Build.VERSION.SDK_INT >= 29) {
                    rbnVar.g(Uri.class, InputStream.class, new rne(context2));
                    rbnVar.g(Uri.class, ParcelFileDescriptor.class, new rnd(context2));
                }
                rbnVar.g(Uri.class, InputStream.class, new rms(contentResolver));
                rbnVar.g(Uri.class, ParcelFileDescriptor.class, new rmq(contentResolver));
                rbnVar.g(Uri.class, AssetFileDescriptor.class, new rmp(contentResolver));
                rbnVar.g(Uri.class, InputStream.class, new rmu());
                rbnVar.g(URL.class, InputStream.class, new rnh());
                rbnVar.g(Uri.class, File.class, new rli(context2));
                rbnVar.g(rlc.class, InputStream.class, new rmw());
                rbnVar.g(byte[].class, ByteBuffer.class, new rka());
                rbnVar.g(byte[].class, InputStream.class, new rke());
                rbnVar.g(Uri.class, Uri.class, rmmVar);
                rbnVar.g(Drawable.class, Drawable.class, rmmVar);
                rbnVar.f(Drawable.class, Drawable.class, new rql());
                rbnVar.m(Bitmap.class, BitmapDrawable.class, new rre(resources));
                rbnVar.m(Bitmap.class, byte[].class, rrdVar);
                rbnVar.m(Drawable.class, byte[].class, new rrf(riiVar, rrdVar, rrgVar));
                rbnVar.m(rqs.class, byte[].class, rrgVar);
                rpy rpyVar2 = new rpy(riiVar, new rpu());
                rbnVar.f(ByteBuffer.class, Bitmap.class, rpyVar2);
                rbnVar.f(ByteBuffer.class, BitmapDrawable.class, new rnn(resources, rpyVar2));
                rbp.a(context2, rawVar, rbnVar, list, rsoVar);
                this.d = false;
                Trace.endSection();
                return rbnVar;
            } catch (Throwable th2) {
                th = th2;
                rboVar = this;
                z = false;
                rboVar.d = z;
                Trace.endSection();
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }
}
