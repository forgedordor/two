package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.RectF;
import com.google.mediapipe.framework.AndroidPacketCreator;
import com.google.mediapipe.framework.Graph;
import com.google.mediapipe.framework.MediaPipeException;
import com.google.mediapipe.framework.Packet;
import com.google.mediapipe.framework.ProtoUtil;
import j$.util.Optional;
import j$.util.function.BiFunction$CC;
import j$.util.function.Consumer$CC;
import java.nio.ByteBuffer;
import java.nio.FloatBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.function.BiFunction;
import java.util.function.Consumer;
import java.util.function.Function;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class ejgg implements ejgd {
    private final ekrg a;
    private evap b;
    private final abuk c;
    private final abvd d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ejgg(abuk abukVar, Optional optional) {
        optional.getClass();
        this.c = abukVar;
        this.a = ekrg.c("com/google/chat/smartmessaging/penpal/ui/util/ImageSegmentationHelperImpl");
        this.d = (abvd) fdct.b(optional);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:119:0x035c  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0382  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0112 A[Catch: UnsatisfiedLinkError -> 0x0158, MediaPipeException -> 0x015f, ejgb -> 0x033d, TryCatch #10 {ejgb -> 0x033d, blocks: (B:23:0x0061, B:25:0x007c, B:27:0x009a, B:29:0x009e, B:32:0x00d9, B:43:0x00f5, B:49:0x010a, B:51:0x0112, B:75:0x01b6, B:81:0x0276, B:84:0x0282, B:86:0x02bc, B:78:0x01d6, B:80:0x0261, B:88:0x02c8, B:89:0x02ed, B:52:0x0124, B:53:0x0141, B:47:0x00ff, B:54:0x0142, B:55:0x0157, B:61:0x0167, B:63:0x016e, B:64:0x0178, B:66:0x017e, B:68:0x0191, B:72:0x019c, B:74:0x01a8, B:90:0x02ee, B:91:0x02f7, B:92:0x02f8, B:93:0x0301, B:94:0x0302, B:95:0x031e, B:100:0x0327, B:101:0x032f, B:20:0x0053), top: B:133:0x0053 }] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0124 A[Catch: UnsatisfiedLinkError -> 0x0158, MediaPipeException -> 0x015f, ejgb -> 0x033d, TryCatch #10 {ejgb -> 0x033d, blocks: (B:23:0x0061, B:25:0x007c, B:27:0x009a, B:29:0x009e, B:32:0x00d9, B:43:0x00f5, B:49:0x010a, B:51:0x0112, B:75:0x01b6, B:81:0x0276, B:84:0x0282, B:86:0x02bc, B:78:0x01d6, B:80:0x0261, B:88:0x02c8, B:89:0x02ed, B:52:0x0124, B:53:0x0141, B:47:0x00ff, B:54:0x0142, B:55:0x0157, B:61:0x0167, B:63:0x016e, B:64:0x0178, B:66:0x017e, B:68:0x0191, B:72:0x019c, B:74:0x01a8, B:90:0x02ee, B:91:0x02f7, B:92:0x02f8, B:93:0x0301, B:94:0x0302, B:95:0x031e, B:100:0x0327, B:101:0x032f, B:20:0x0053), top: B:133:0x0053 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001d  */
    @Override // defpackage.ejgd
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(Context context, Bitmap bitmap, fcxy fcxyVar) throws Throwable {
        ejge ejgeVar;
        abvd abvdVar;
        Object obj;
        Bitmap bitmap2;
        abvd abvdVar2;
        int i;
        AndroidPacketCreator androidPacketCreator;
        euxm euxmVar;
        Packet packetCreate;
        int i2;
        int i3;
        int i4;
        int i5;
        ejgg ejggVar = this;
        String str = "The size of the buffer should be: ";
        if (fcxyVar instanceof ejge) {
            ejgeVar = (ejge) fcxyVar;
            int i6 = ejgeVar.d;
            if ((i6 & Integer.MIN_VALUE) != 0) {
                ejgeVar.d = i6 - Integer.MIN_VALUE;
            } else {
                ejgeVar = new ejge(ejggVar, fcxyVar);
            }
        }
        Object obj2 = ejgeVar.b;
        fcyl fcylVar = fcyl.a;
        int i7 = ejgeVar.d;
        try {
            if (i7 == 0) {
                fctl.b(obj2);
                ArrayList arrayList = new ArrayList();
                try {
                    ejgeVar.e = bitmap;
                    try {
                        try {
                            ejgeVar.a = arrayList;
                            ejgeVar.d = 1;
                            if (ejggVar.c(context, ejgeVar) == fcylVar) {
                                return fcylVar;
                            }
                            obj = arrayList;
                            bitmap2 = bitmap;
                        } catch (MediaPipeException e) {
                            e = e;
                            str = "segment";
                            ejggVar = this;
                            ((ekrd) ejggVar.a.i().h("com/google/chat/smartmessaging/penpal/ui/util/ImageSegmentationHelperImpl", str, 103, "ImageSegmentationHelperImpl.kt")).t("Error segmenting image", e);
                            abvdVar = ejggVar.d;
                            if (abvdVar != null) {
                                abvdVar.b(dnwz.g);
                            }
                            throw new ejgb(ejga.d, e);
                        }
                    } catch (ejgb e2) {
                        throw e2;
                    }
                } catch (UnsatisfiedLinkError e3) {
                    e = e3;
                    str = "segment";
                    ejggVar = this;
                    ((ekrd) ejggVar.a.i().h("com/google/chat/smartmessaging/penpal/ui/util/ImageSegmentationHelperImpl", str, 107, "ImageSegmentationHelperImpl.kt")).t("Missing native code dependency for segmentation", e);
                    abvdVar2 = ejggVar.d;
                    if (abvdVar2 != null) {
                        abvdVar2.b(dnwz.f);
                    }
                    throw new ejgb(ejga.f, e);
                }
            } else {
                if (i7 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                obj = ejgeVar.a;
                bitmap2 = ejgeVar.e;
                try {
                    fctl.b(obj2);
                } catch (UnsatisfiedLinkError e4) {
                    e = e4;
                    str = "segment";
                    ((ekrd) ejggVar.a.i().h("com/google/chat/smartmessaging/penpal/ui/util/ImageSegmentationHelperImpl", str, 107, "ImageSegmentationHelperImpl.kt")).t("Missing native code dependency for segmentation", e);
                    abvdVar2 = ejggVar.d;
                    if (abvdVar2 != null) {
                    }
                    throw new ejgb(ejga.f, e);
                }
            }
            ekrg ekrgVar = ejggVar.a;
            ((ekrd) ekrgVar.h().h("com/google/chat/smartmessaging/penpal/ui/util/ImageSegmentationHelperImpl", "segment", 84, "ImageSegmentationHelperImpl.kt")).q("MediaPipe ImageSegmenter has been setup");
            euxl euxlVarA = euxg.a(bitmap2);
            evap evapVar = ejggVar.b;
            if (evapVar == null) {
                return null;
            }
            evad evadVarB = evad.c().b();
            evad.c().b();
            int i8 = euxlVarA.b;
            int i9 = euxlVarA.c;
            evah evahVar = new evah(i8, i9, evadVarB);
            int i10 = evahVar.a;
            try {
                if (i10 <= 0 || (i = evahVar.b) <= 0) {
                    throw new IllegalArgumentException("Both outputWidth and outputHeight must be larger than 0.");
                }
                Optional optional = ((evaa) evahVar.c).a;
                optional.isPresent();
                Object obj3 = obj;
                HashMap map = new HashMap();
                String str2 = evapVar.b;
                AndroidPacketCreator androidPacketCreator2 = evapVar.a.b;
                euxo euxoVar = (euxo) Collections.singletonList(euxlVarA.a().a()).get(0);
                try {
                    if (euxoVar.b() == 2) {
                        ByteBuffer byteBufferA = euxj.a(euxlVarA);
                        int iA = euxoVar.a();
                        int i11 = iA != 1 ? iA != 2 ? iA != 8 ? 0 : 1 : 3 : 4;
                        if (i11 == 0) {
                            throw new UnsupportedOperationException("Unsupported MediaPipe Image image format: " + euxoVar.a());
                        }
                        if (i11 == 4) {
                            i4 = i8 * 4;
                        } else if (i11 == 3) {
                            i4 = (((i8 * 3) + 3) / 4) * 4;
                        } else {
                            i2 = i8;
                            i3 = 1;
                            i5 = i2 * i9;
                            if (byteBufferA.capacity() == i5) {
                                throw new IllegalArgumentException("The size of the buffer should be: " + i5 + " but is " + byteBufferA.capacity());
                            }
                            androidPacketCreator = androidPacketCreator2;
                            packetCreate = Packet.create(androidPacketCreator2.nativeCreateCpuImage(androidPacketCreator2.a.a(), byteBufferA, i8, i9, i2, i3));
                        }
                        i3 = i11;
                        i2 = i4;
                        i5 = i2 * i9;
                        if (byteBufferA.capacity() == i5) {
                        }
                    } else {
                        androidPacketCreator = androidPacketCreator2;
                        try {
                            if (euxoVar.b() != 1) {
                                euxoVar.b();
                                throw new UnsupportedOperationException("Unsupported Image container type: " + euxoVar.b());
                            }
                            Iterator it = euxlVarA.a.entrySet().iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    euxmVar = null;
                                    break;
                                }
                                Map.Entry entry = (Map.Entry) it.next();
                                if (((euxo) entry.getKey()).b() == 1) {
                                    euxmVar = (euxm) entry.getValue();
                                    break;
                                }
                            }
                            if (euxmVar == null) {
                                throw new IllegalArgumentException("Extracting Bitmap from a MPImage created by objects other than Bitmap is not supported");
                            }
                            Bitmap bitmap3 = ((euxi) euxmVar).a;
                            if (bitmap3.getConfig() != Bitmap.Config.ARGB_8888) {
                                throw new UnsupportedOperationException("bitmap must use ARGB_8888 config.");
                            }
                            packetCreate = Packet.create(androidPacketCreator.nativeCreateRgbaImage(androidPacketCreator.a.a(), bitmap3));
                        } catch (MediaPipeException e5) {
                            e = e5;
                            str = "segment";
                            ejggVar = this;
                            ((ekrd) ejggVar.a.i().h("com/google/chat/smartmessaging/penpal/ui/util/ImageSegmentationHelperImpl", str, 103, "ImageSegmentationHelperImpl.kt")).t("Error segmenting image", e);
                            abvdVar = ejggVar.d;
                            if (abvdVar != null) {
                            }
                            throw new ejgb(ejga.d, e);
                        } catch (UnsatisfiedLinkError e6) {
                            e = e6;
                            str = "segment";
                            ejggVar = this;
                            ((ekrd) ejggVar.a.i().h("com/google/chat/smartmessaging/penpal/ui/util/ImageSegmentationHelperImpl", str, 107, "ImageSegmentationHelperImpl.kt")).t("Missing native code dependency for segmentation", e);
                            abvdVar2 = ejggVar.d;
                            if (abvdVar2 != null) {
                            }
                            throw new ejgb(ejga.f, e);
                        }
                    }
                    map.put(str2, packetCreate);
                    Graph graph = androidPacketCreator.a;
                    map.put("output_size_in", Packet.create(androidPacketCreator.nativeCreateInt32Pair(graph.a(), i10, i)));
                    String str3 = evapVar.c;
                    if (!str3.isEmpty()) {
                        optional.isPresent();
                        RectF rectF = new RectF(0.0f, 0.0f, 1.0f, 1.0f);
                        euww euwwVar = (euww) euwx.a.createBuilder();
                        float fCenterX = rectF.centerX();
                        euwwVar.copyOnWrite();
                        euwx euwxVar = (euwx) euwwVar.instance;
                        euwxVar.b |= 1;
                        euwxVar.c = fCenterX;
                        float fCenterY = rectF.centerY();
                        euwwVar.copyOnWrite();
                        euwx euwxVar2 = (euwx) euwwVar.instance;
                        euwxVar2.b = 2 | euwxVar2.b;
                        euwxVar2.d = fCenterY;
                        float fWidth = rectF.width();
                        euwwVar.copyOnWrite();
                        euwx euwxVar3 = (euwx) euwwVar.instance;
                        euwxVar3.b |= 8;
                        euwxVar3.f = fWidth;
                        float fHeight = rectF.height();
                        euwwVar.copyOnWrite();
                        euwx euwxVar4 = (euwx) euwwVar.instance;
                        euwxVar4.b = 4 | euwxVar4.b;
                        euwxVar4.e = fHeight;
                        euwwVar.copyOnWrite();
                        euwx euwxVar5 = (euwx) euwwVar.instance;
                        euwxVar5.b |= 16;
                        euwxVar5.g = 0.0f;
                        euwx euwxVar6 = (euwx) euwwVar.build();
                        int i12 = ProtoUtil.b;
                        ProtoUtil.SerializedMessage serializedMessage = new ProtoUtil.SerializedMessage();
                        serializedMessage.typeName = ProtoUtil.a(euwxVar6.getClass());
                        if (serializedMessage.typeName == null) {
                            throw new NoSuchElementException("Cannot determine the protobuf type name for class: " + String.valueOf(euwxVar6.getClass()) + ". Have you called ProtoUtil.registerTypeName?");
                        }
                        serializedMessage.value = euwxVar6.toByteArray();
                        map.put(str3, Packet.create(androidPacketCreator.nativeCreateProto(graph.a(), serializedMessage)));
                    }
                    evar evarVar = (evar) evapVar.a.a(map);
                    if (evarVar == null) {
                        return null;
                    }
                    euxl euxlVar = (euxl) ((List) evarVar.c().get()).get(0);
                    ejgc ejgcVar = new ejgc();
                    FloatBuffer floatBufferAsFloatBuffer = euxj.a(euxlVar).asFloatBuffer();
                    floatBufferAsFloatBuffer.getClass();
                    ejgcVar.a = floatBufferAsFloatBuffer;
                    ejgcVar.b = euxlVar.b;
                    ejgcVar.c = euxlVar.c;
                    ((ArrayList) obj3).add(ejgcVar);
                    ((ekrd) ekrgVar.h().h("com/google/chat/smartmessaging/penpal/ui/util/ImageSegmentationHelperImpl", "segment", 99, "ImageSegmentationHelperImpl.kt")).q("Valid segmentation result returned from MediaPipe");
                    return obj3;
                } catch (MediaPipeException e7) {
                    e = e7;
                    ejggVar = this;
                    str = "segment";
                    ((ekrd) ejggVar.a.i().h("com/google/chat/smartmessaging/penpal/ui/util/ImageSegmentationHelperImpl", str, 103, "ImageSegmentationHelperImpl.kt")).t("Error segmenting image", e);
                    abvdVar = ejggVar.d;
                    if (abvdVar != null) {
                    }
                    throw new ejgb(ejga.d, e);
                } catch (UnsatisfiedLinkError e8) {
                    e = e8;
                    ejggVar = this;
                    str = "segment";
                    ((ekrd) ejggVar.a.i().h("com/google/chat/smartmessaging/penpal/ui/util/ImageSegmentationHelperImpl", str, 107, "ImageSegmentationHelperImpl.kt")).t("Missing native code dependency for segmentation", e);
                    abvdVar2 = ejggVar.d;
                    if (abvdVar2 != null) {
                    }
                    throw new ejgb(ejga.f, e);
                }
            } catch (MediaPipeException e9) {
                e = e9;
            } catch (UnsatisfiedLinkError e10) {
                e = e10;
            }
        } catch (MediaPipeException e11) {
            e = e11;
            str = "segment";
        } catch (ejgb e12) {
            throw e12;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ejgd
    public final void b() {
        evap evapVar = this.b;
        if (evapVar != null) {
            evapVar.close();
        }
        this.b = null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(Context context, fcxy fcxyVar) throws Throwable {
        ejgf ejgfVar;
        Object obj;
        evaf evafVar;
        euza euzaVar;
        String str;
        if (fcxyVar instanceof ejgf) {
            ejgfVar = (ejgf) fcxyVar;
            int i = ejgfVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                ejgfVar.d = i - Integer.MIN_VALUE;
            } else {
                ejgfVar = new ejgf(this, fcxyVar);
            }
        }
        Object obj2 = ejgfVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = ejgfVar.d;
        try {
            if (i2 == 0) {
                fctl.b(obj2);
                System.loadLibrary("mediapipe_tasks_vision_jni");
                evaf evafVar2 = new evaf();
                evafVar2.a();
                evafVar2.b = "en";
                evafVar2.c = true;
                evafVar2.f = (byte) 3;
                abuk abukVar = this.c;
                ejgfVar.a = context;
                ejgfVar.e = evafVar2;
                ejgfVar.d = 1;
                Object objC = ((fdkf) abukVar.c.a()).c(ejgfVar);
                if (objC == fcylVar) {
                    return fcylVar;
                }
                obj = context;
                evafVar = evafVar2;
                obj2 = objC;
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                evafVar = ejgfVar.e;
                obj = ejgfVar.a;
                fctl.b(obj2);
            }
            ByteBuffer byteBuffer = (ByteBuffer) obj2;
            if (byteBuffer == null) {
                throw new IllegalStateException("Emotify model bytes were null");
            }
            euyw euywVarF = euza.f();
            ((euyq) euywVarF).b = Optional.of(byteBuffer);
            euywVarF.b();
            euys euysVar = new euys();
            euysVar.a = -1;
            euysVar.c = (byte) (euysVar.c | 1);
            euysVar.a(false);
            euysVar.a(true);
            if (euysVar.c != 3) {
                StringBuilder sb = new StringBuilder();
                if ((euysVar.c & 1) == 0) {
                    sb.append(" numThreads");
                }
                if ((euysVar.c & 2) == 0) {
                    sb.append(" useXnnpack");
                }
                throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
            }
            ((euyq) euywVarF).c = Optional.of(new euyt(euysVar.a, euysVar.b));
            evafVar.a = euywVarF.c();
            evafVar.a();
            if (evafVar.f == 3 && (euzaVar = evafVar.a) != null && evafVar.g != 0 && (str = evafVar.b) != null) {
                evag evagVar = new evag(euzaVar, str, evafVar.c, evafVar.d, evafVar.e);
                List list = evap.e;
                if (!evagVar.a) {
                    throw new IllegalArgumentException("At least one of `outputConfidenceMasks` and `outputCategoryMask` must be set.");
                }
                ArrayList arrayList = new ArrayList();
                BiFunction biFunction = new BiFunction() { // from class: evai
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    public final /* synthetic */ BiFunction andThen(Function function) {
                        return BiFunction$CC.$default$andThen(this, function);
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.BiFunction
                    public final Object apply(Object obj3, Object obj4) {
                        List list2 = evap.e;
                        ((List) obj3).add((String) obj4);
                        return Integer.valueOf(r2.size() - 1);
                    }
                };
                int iIntValue = ((Integer) biFunction.apply(arrayList, "CONFIDENCE_MASKS:confidence_masks")).intValue();
                int iIntValue2 = ((Integer) biFunction.apply(arrayList, "QUALITY_SCORES:quality_scores")).intValue();
                int iIntValue3 = ((Integer) biFunction.apply(arrayList, "IMAGE:image_out")).intValue();
                final euze euzeVar = new euze();
                euzeVar.a = new eval(iIntValue3, evagVar, iIntValue, iIntValue2);
                Optional optional = evagVar.b;
                optional.ifPresent(new Consumer() { // from class: evaj
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Consumer
                    /* renamed from: accept */
                    public final void z(Object obj3) {
                        euzeVar.b = (euzd) obj3;
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    public final /* synthetic */ Consumer andThen(Consumer consumer) {
                        return Consumer$CC.$default$andThen(this, consumer);
                    }
                });
                evagVar.c.ifPresent(new Consumer() { // from class: evak
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Consumer
                    /* renamed from: accept */
                    public final void z(Object obj3) {
                        euzeVar.c = (euzb) obj3;
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    public final /* synthetic */ Consumer andThen(Consumer consumer) {
                        return Consumer$CC.$default$andThen(this, consumer);
                    }
                });
                euzf euzfVarH = euzg.h();
                euzfVarH.d(evap.class.getSimpleName());
                ((euyu) euzfVarH).a = "IMAGE";
                ((euyu) euzfVarH).b = "mediapipe.tasks.vision.image_segmenter.ImageSegmenterGraph";
                euzfVarH.b(evap.e);
                euzfVarH.c(arrayList);
                ((euyu) euzfVarH).c = evagVar;
                euzfVarH.e();
                euzo euzoVarB = euzo.b((Context) obj, euzfVarH.f(), euzeVar);
                optional.isPresent();
                this.b = new evap(euzoVarB);
                return fctx.a;
            }
            StringBuilder sb2 = new StringBuilder();
            if (evafVar.a == null) {
                sb2.append(" baseOptions");
            }
            if (evafVar.g == 0) {
                sb2.append(" runningMode");
            }
            if (evafVar.b == null) {
                sb2.append(" displayNamesLocale");
            }
            if ((evafVar.f & 1) == 0) {
                sb2.append(" outputConfidenceMasks");
            }
            if ((evafVar.f & 2) == 0) {
                sb2.append(" outputCategoryMask");
            }
            throw new IllegalStateException("Missing required properties:".concat(sb2.toString()));
        } catch (Exception e) {
            abvd abvdVar = this.d;
            if (abvdVar != null) {
                abvdVar.b(dnwz.a);
            }
            ((ekrd) ((ekrd) this.a.i()).g(e).h("com/google/chat/smartmessaging/penpal/ui/util/ImageSegmentationHelperImpl", "setupImageSegmenter", 68, "ImageSegmentationHelperImpl.kt")).q("Error loading Emotify model");
            throw new ejgb(ejga.e, e);
        }
    }
}
