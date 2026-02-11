package defpackage;

import android.animation.Animator;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Picture;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.google.android.apps.messaging.R;
import java.util.Map;

/* compiled from: PG */
/* loaded from: classes.dex */
public class pnw extends pmx {
    private static final String[] w = {"android:visibility:visibility", "android:visibility:parent"};
    public int v = 3;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void O(pnh pnhVar) {
        Integer numValueOf = Integer.valueOf(pnhVar.b.getVisibility());
        Map map = pnhVar.a;
        map.put("android:visibility:visibility", numValueOf);
        map.put("android:visibility:parent", pnhVar.b.getParent());
        int[] iArr = new int[2];
        pnhVar.b.getLocationOnScreen(iArr);
        map.put("android:visibility:screenLocation", iArr);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0070, code lost:
    
        if (r9 == 0) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x007c, code lost:
    
        if (r0.e == null) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x008a, code lost:
    
        if (r0.c == 0) goto L22;
     */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x002f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static final pnv P(pnh pnhVar, pnh pnhVar2) {
        pnv pnvVar = new pnv();
        pnvVar.a = false;
        pnvVar.b = false;
        if (pnhVar != null) {
            Map map = pnhVar.a;
            if (map.containsKey("android:visibility:visibility")) {
                pnvVar.c = ((Integer) map.get("android:visibility:visibility")).intValue();
                pnvVar.e = (ViewGroup) map.get("android:visibility:parent");
            } else {
                pnvVar.c = -1;
                pnvVar.e = null;
            }
        }
        if (pnhVar2 != null) {
            Map map2 = pnhVar2.a;
            if (map2.containsKey("android:visibility:visibility")) {
                pnvVar.d = ((Integer) map2.get("android:visibility:visibility")).intValue();
                pnvVar.f = (ViewGroup) map2.get("android:visibility:parent");
            } else {
                pnvVar.d = -1;
                pnvVar.f = null;
            }
        }
        if (pnhVar != null && pnhVar2 != null) {
            int i = pnvVar.c;
            int i2 = pnvVar.d;
            if (i != i2 || pnvVar.e != pnvVar.f) {
                if (i != i2) {
                    if (i != 0) {
                    }
                    pnvVar.b = false;
                } else {
                    if (pnvVar.f != null) {
                    }
                    pnvVar.b = false;
                }
            }
            return pnvVar;
        }
        if (pnhVar != null || pnvVar.d != 0) {
            if (pnhVar2 == null) {
            }
            return pnvVar;
        }
        pnvVar.b = true;
        pnvVar.a = true;
        return pnvVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.pmx
    public final boolean D(pnh pnhVar, pnh pnhVar2) {
        if (pnhVar == null && pnhVar2 == null) {
            return false;
        }
        if (pnhVar != null && pnhVar2 != null) {
            if (pnhVar2.a.containsKey("android:visibility:visibility") != pnhVar.a.containsKey("android:visibility:visibility")) {
                return false;
            }
        }
        pnv pnvVarP = P(pnhVar, pnhVar2);
        if (pnvVarP.a) {
            return pnvVarP.c == 0 || pnvVarP.d == 0;
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:44:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x01c9  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0201  */
    @Override // defpackage.pmx
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Animator a(ViewGroup viewGroup, pnh pnhVar, pnh pnhVar2) {
        boolean z;
        int i;
        Animator animator;
        char c;
        int i2;
        View view;
        ViewGroup viewGroup2;
        int i3;
        Bitmap bitmapCreateBitmap;
        pnh pnhVar3 = pnhVar;
        pnv pnvVarP = P(pnhVar, pnhVar2);
        if (!pnvVarP.a || (pnvVarP.e == null && pnvVarP.f == null)) {
            return null;
        }
        int i4 = 1;
        if (pnvVarP.b) {
            if ((this.v & 1) == 1 && pnhVar2 != null) {
                if (pnhVar3 == null) {
                    View view2 = (View) pnhVar2.b.getParent();
                    if (!P(k(view2, false), l(view2, false)).a) {
                        pnhVar3 = null;
                    }
                }
                return g(viewGroup, pnhVar2.b, pnhVar3);
            }
            return null;
        }
        int i5 = pnvVarP.d;
        if ((this.v & 2) != 2 || pnhVar3 == null) {
            return null;
        }
        View view3 = pnhVar3.b;
        View view4 = pnhVar2 != null ? pnhVar2.b : null;
        View view5 = (View) view3.getTag(R.id.save_overlay_view);
        if (view5 != null) {
            i = i5;
            view4 = null;
            animator = null;
            c = 1;
            i2 = 0;
        } else if (view4 == null || view4.getParent() == null) {
            if (view4 != null) {
                z = false;
                view5 = view4;
                view4 = null;
            } else {
                view4 = null;
                view5 = null;
                z = true;
            }
            if (!z) {
                i = i5;
                animator = null;
                c = 1;
                i2 = 0;
                i4 = 0;
            } else if (view3.getParent() == null) {
                i = i5;
                view5 = view3;
                animator = null;
                c = 1;
                i4 = 0;
                i2 = 0;
            } else if (view3.getParent() instanceof View) {
                View view6 = (View) view3.getParent();
                if (P(l(view6, true), k(view6, true)).a) {
                    i = i5;
                    animator = null;
                    c = 1;
                    i2 = 0;
                    view = view4;
                    int id = view6.getId();
                    if (view6.getParent() == null && id != -1) {
                        viewGroup.findViewById(id);
                    }
                } else {
                    Matrix matrix = new Matrix();
                    matrix.setTranslate(-view6.getScrollX(), -view6.getScrollY());
                    pno pnoVar = pnn.a;
                    pnoVar.e(view3, matrix);
                    pnoVar.f(viewGroup, matrix);
                    animator = null;
                    RectF rectF = new RectF(0.0f, 0.0f, view3.getWidth(), view3.getHeight());
                    matrix.mapRect(rectF);
                    int iRound = Math.round(rectF.left);
                    int iRound2 = Math.round(rectF.top);
                    int iRound3 = Math.round(rectF.right);
                    c = 1;
                    int iRound4 = Math.round(rectF.bottom);
                    i2 = 0;
                    ImageView imageView = new ImageView(view3.getContext());
                    imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
                    boolean zIsAttachedToWindow = view3.isAttachedToWindow();
                    boolean zIsAttachedToWindow2 = viewGroup.isAttachedToWindow();
                    if (zIsAttachedToWindow) {
                        view = view4;
                        viewGroup2 = null;
                        i3 = 0;
                    } else if (zIsAttachedToWindow2) {
                        viewGroup2 = (ViewGroup) view3.getParent();
                        int iIndexOfChild = viewGroup2.indexOfChild(view3);
                        ley.k(viewGroup, view3);
                        view = view4;
                        i3 = iIndexOfChild;
                    } else {
                        i = i5;
                        view = view4;
                        bitmapCreateBitmap = null;
                        if (bitmapCreateBitmap != null) {
                            imageView.setImageBitmap(bitmapCreateBitmap);
                        }
                        imageView.measure(View.MeasureSpec.makeMeasureSpec(iRound3 - iRound, 1073741824), View.MeasureSpec.makeMeasureSpec(iRound4 - iRound2, 1073741824));
                        imageView.layout(iRound, iRound2, iRound3, iRound4);
                        view5 = imageView;
                    }
                    int iRound5 = Math.round(rectF.width());
                    i = i5;
                    int iRound6 = Math.round(rectF.height());
                    if (iRound5 <= 0 || iRound6 <= 0) {
                        bitmapCreateBitmap = null;
                    } else {
                        float fMin = Math.min(1.0f, 1048576.0f / (iRound5 * iRound6));
                        int iRound7 = Math.round(iRound5 * fMin);
                        int iRound8 = Math.round(iRound6 * fMin);
                        matrix.postTranslate(-rectF.left, -rectF.top);
                        matrix.postScale(fMin, fMin);
                        if (png.a) {
                            Picture picture = new Picture();
                            Canvas canvasBeginRecording = picture.beginRecording(iRound7, iRound8);
                            canvasBeginRecording.concat(matrix);
                            view3.draw(canvasBeginRecording);
                            picture.endRecording();
                            bitmapCreateBitmap = Bitmap.createBitmap(picture);
                        } else {
                            bitmapCreateBitmap = Bitmap.createBitmap(iRound7, iRound8, Bitmap.Config.ARGB_8888);
                            Canvas canvas = new Canvas(bitmapCreateBitmap);
                            canvas.concat(matrix);
                            view3.draw(canvas);
                        }
                    }
                    if (!zIsAttachedToWindow) {
                        viewGroup.getOverlay().remove(view3);
                        viewGroup2.addView(view3, i3);
                    }
                    if (bitmapCreateBitmap != null) {
                    }
                    imageView.measure(View.MeasureSpec.makeMeasureSpec(iRound3 - iRound, 1073741824), View.MeasureSpec.makeMeasureSpec(iRound4 - iRound2, 1073741824));
                    imageView.layout(iRound, iRound2, iRound3, iRound4);
                    view5 = imageView;
                }
                i4 = i2;
                view4 = view;
            }
        } else {
            if (i5 == 4 || view3 == view4) {
                view5 = null;
                z = false;
            }
            if (!z) {
            }
        }
        if (view5 == null) {
            if (view4 == null) {
                return animator;
            }
            int visibility = view4.getVisibility();
            pnn.d(view4, i2);
            Animator animatorF = f(viewGroup, view4, pnhVar3, pnhVar2);
            if (animatorF == null) {
                pnn.d(view4, visibility);
                return animatorF;
            }
            pnt pntVar = new pnt(view4, i);
            animatorF.addListener(pntVar);
            j().F(pntVar);
            return animatorF;
        }
        if (i4 == 0) {
            int[] iArr = (int[]) pnhVar3.a.get("android:visibility:screenLocation");
            int i6 = iArr[i2];
            int i7 = iArr[c];
            int[] iArr2 = new int[2];
            viewGroup.getLocationOnScreen(iArr2);
            view5.offsetLeftAndRight((i6 - iArr2[i2]) - view5.getLeft());
            view5.offsetTopAndBottom((i7 - iArr2[c]) - view5.getTop());
            ley.k(viewGroup, view5);
        }
        Animator animatorF2 = f(viewGroup, view5, pnhVar3, pnhVar2);
        if (i4 == 0) {
            if (animatorF2 == null) {
                viewGroup.getOverlay().remove(view5);
                return animatorF2;
            }
            view3.setTag(R.id.save_overlay_view, view5);
            pnu pnuVar = new pnu(this, viewGroup, view5, view3);
            animatorF2.addListener(pnuVar);
            animatorF2.addPauseListener(pnuVar);
            j().F(pnuVar);
        }
        return animatorF2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.pmx
    public final void b(pnh pnhVar) {
        O(pnhVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.pmx
    public void c(pnh pnhVar) {
        O(pnhVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.pmx
    public final String[] e() {
        return w;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public Animator f(ViewGroup viewGroup, View view, pnh pnhVar, pnh pnhVar2) {
        throw null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public Animator g(ViewGroup viewGroup, View view, pnh pnhVar) {
        throw null;
    }
}
