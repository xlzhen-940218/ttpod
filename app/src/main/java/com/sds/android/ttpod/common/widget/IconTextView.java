package com.sds.android.ttpod.common.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.view.animation.Animation;
import android.widget.ImageView;

import com.sds.android.sdk.lib.util.StringUtils;
import com.sds.android.ttpod.R;
import com.sds.android.ttpod.common.p083b.DisplayUtils;

public class IconTextView extends View {

    private static final Matrix.ScaleToFit[] SCALE_TO_FIT_ARRAY = {Matrix.ScaleToFit.FILL, Matrix.ScaleToFit.START, Matrix.ScaleToFit.CENTER, Matrix.ScaleToFit.END};

    private int drawableWidth;

    private int drawableHeight;

    private Matrix drawMatrix;

    private Matrix matrix;

    private ImageView.ScaleType scaleType;

    private RectF tempSrcRect;

    private RectF tempDstRect;

    private Drawable drawable;

    private Drawable checkedDrawable;

    private TextPaint textPaint;

    private boolean hasCustomTextSize;

    private int textBaselineOffset;

    private String selectedText;

    private ColorStateList textColorStateList;

    private String unselectedText;

    private ColorStateList checkedTextColorStateList;

    private String bkgText;

    private int bkgTextColor;

    private OnCheckedChangeListener onCheckedChangeListener;

    private boolean checkable;

    private boolean checked;

    private View.OnClickListener internalClickListener;

    public interface OnCheckedChangeListener {
        void onCheckedChanged(IconTextView iconTextView, boolean checked, boolean fromUser);
    }

    public IconTextView(Context context) {
        super(context);
        this.tempSrcRect = new RectF();
        this.tempDstRect = new RectF();
        this.internalClickListener = new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                IconTextView.this.setChecked(!IconTextView.this.checked, true);
            }
        };
        init(context, (AttributeSet) null, 0);
    }

    public IconTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.tempSrcRect = new RectF();
        this.tempDstRect = new RectF();
        this.internalClickListener = new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                IconTextView.this.setChecked(!IconTextView.this.checked, true);
            }
        };
        init(context, attributeSet, 0);
    }

    public IconTextView(Context context, AttributeSet attributeSet, int defStyle) {
        super(context, attributeSet, defStyle);
        this.tempSrcRect = new RectF();
        this.tempDstRect = new RectF();
        this.internalClickListener = new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                IconTextView.this.setChecked(!IconTextView.this.checked, true);
            }
        };
        init(context, attributeSet, defStyle);
    }

    private void init(Context context, AttributeSet attributeSet, int defStyle) {
        int textSize;
        CharSequence text;
        ColorStateList textColor;
        int defaultSize = (int) TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_SP, 14.0f, context.getResources().getDisplayMetrics());
        if (attributeSet != null) {
            TypedArray typedArray = context.obtainStyledAttributes(attributeSet, R.styleable.IconTextView, defStyle, 0);
            text = null;
            textSize = defaultSize;
            textColor = null;
            for (int indexCount = typedArray != null ? typedArray.getIndexCount() - 1 : -1; indexCount >= 0; indexCount--) {
                int index = typedArray.getIndex(indexCount);
                if (index == R.styleable.IconTextView_text) {
                    text = typedArray.getText(index);
                } else if (index == R.styleable.IconTextView_textColor) {
                    textColor = typedArray.getColorStateList(index);
                } else if (index == R.styleable.IconTextView_textSize) {
                    textSize = typedArray.getDimensionPixelSize(index, textSize);
                    this.hasCustomTextSize = true;
                } else if (index == R.styleable.IconTextView_bkgText) {
                    if (typedArray.getText(index) != null)
                        this.bkgText = typedArray.getText(index).toString();
                } else if (index == R.styleable.IconTextView_bkgTextColor) {
                    if (typedArray.getColorStateList(index) != null)
                        this.bkgTextColor = typedArray.getColorStateList(index).getDefaultColor();
                }
            }
            if (typedArray != null) {
                typedArray.recycle();
            }
        } else {
            textSize = defaultSize;
            text = null;
            textColor = null;
        }
        this.matrix = new Matrix();
        this.scaleType = ImageView.ScaleType.FIT_CENTER;
        this.textPaint = new TextPaint(1);
        this.textPaint.setTextAlign(Paint.Align.CENTER);
        this.textPaint.setTypeface(DisplayUtils.getIconFontTTF());
        if (textColor == null) {
            textColor = context.getResources().getColorStateList(R.color.setting_item_icon_color);
        }
        setTextColor(textColor);
        setTextSize(textSize);
        setText(text != null ? text.toString() : null);
    }

    public void setCheckable(boolean checkable) {
        this.checkable = checkable;
        setClickable(checkable);
        setOnClickListener(checkable ? this.internalClickListener : null);
    }

    public void setText(String text) {
        this.selectedText = text;
        this.drawable = null;
        this.checkedDrawable = null;
        requestLayout();
        invalidate();
    }

    public void setText(int resId) {
        setText(getContext().getString(resId));
    }

    public void setText(String text, String checkedText) {
        this.selectedText = text;
        this.unselectedText = checkedText;
        this.drawable = null;
        this.checkedDrawable = null;
        requestLayout();
        invalidate();
    }

    public void setText(int textResId, int checkedTextResId) {
        Resources resources = getContext().getResources();
        setText(resources.getString(textResId), resources.getString(checkedTextResId));
    }

    public void setTextColor(int color) {
        setTextColor(ColorStateList.valueOf(color));
    }

    public void setTextColor(ColorStateList colorStateList) {
        if (colorStateList == null) {
            throw new NullPointerException();
        }
        this.textColorStateList = colorStateList;
        invalidate();
    }

    public void setTextColor(ColorStateList normalColor, ColorStateList checkedColor) {
        if (normalColor == null) {
            if (checkedColor != null) {
                setTextColor(checkedColor);
                return;
            }
            return;
        }
        this.textColorStateList = normalColor;
        this.checkedTextColorStateList = checkedColor;
        invalidate();
    }

    public void setBkgTextColor(int color) {
        this.bkgTextColor = color;
        invalidate();
    }

    public void setImageResource(int resId) {
        if (resId != 0) {
            setImageDrawable(getContext().getResources().getDrawable(resId));
        } else {
            setImageDrawable(null);
        }
    }

    public void setImageDrawable(Drawable drawable) {
        if (this.drawable != drawable) {
            int oldWidth = this.drawableWidth;
            int oldHeight = this.drawableHeight;
            updateDrawable(drawable);
            if (oldWidth != this.drawableWidth || oldHeight != this.drawableHeight) {
                requestLayout();
            }
            invalidate();
        }
        this.selectedText = null;
    }

    private void updateDrawable(Drawable drawable) {
        if (this.drawable != null) {
            this.drawable.setCallback(null);
            unscheduleDrawable(this.drawable);
        }
        this.drawable = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
            if (drawable.isStateful()) {
                drawable.setState(getDrawableState());
            }
            drawable.setVisible(getVisibility() == View.VISIBLE, true);
            this.drawableWidth = drawable.getIntrinsicWidth();
            this.drawableHeight = drawable.getIntrinsicHeight();
            configureBounds();
            return;
        }
        this.drawableWidth = -1;
        this.drawableHeight = -1;
    }

    @Override
    protected void onDraw(Canvas canvas) {
        if (isImageMode()) {
            drawImage(canvas);
        } else {
            drawIconText(canvas);
        }
    }

    private boolean isImageMode() {
        return StringUtils.isEmpty(this.selectedText) && StringUtils.isEmpty(this.unselectedText);
    }

    private void drawIconText(Canvas canvas) {
        int paddingLeft = getPaddingLeft();
        int width = (getWidth() - paddingLeft) - getPaddingRight();
        int height = getHeight() - getPaddingBottom();
        if (this.hasCustomTextSize) {
            canvas.save();
            canvas.clipRect(paddingLeft, getPaddingTop(), paddingLeft + width, height);
        }
        if (!StringUtils.isEmpty(this.bkgText)) {
            this.textPaint.setColor(this.bkgTextColor);
            canvas.drawText(this.bkgText, (width >> 1) + paddingLeft, height - this.textBaselineOffset, this.textPaint);
        }
        ColorStateList colorStateList = (this.checkable && this.checked && this.checkedTextColorStateList != null) ? this.checkedTextColorStateList : this.textColorStateList;
        this.textPaint.setColor(colorStateList.getColorForState(getDrawableState(), colorStateList.getDefaultColor()));
        String text = (this.checkable && this.checked) ? this.unselectedText : this.selectedText;
        if (text == null) {
            text = "";
        }
        canvas.drawText(text, paddingLeft + (width >> 1), height - this.textBaselineOffset, this.textPaint);
        if (this.hasCustomTextSize) {
            canvas.restore();
        }
    }

    private void drawImage(Canvas canvas) {
        Drawable currentDrawable = (this.checkable && this.checked) ? this.checkedDrawable : this.drawable;
        if (currentDrawable != null && this.drawableWidth != 0 && this.drawableHeight != 0) {
            int paddingTop = getPaddingTop();
            int paddingLeft = getPaddingLeft();
            if (this.drawMatrix == null && paddingTop == 0 && paddingLeft == 0) {
                currentDrawable.draw(canvas);
                return;
            }
            int saveCount = canvas.getSaveCount();
            canvas.save();
            canvas.translate(paddingLeft, paddingTop);
            if (this.drawMatrix != null) {
                canvas.concat(this.drawMatrix);
            }
            currentDrawable.draw(canvas);
            canvas.restoreToCount(saveCount);
        }
    }

    @Override
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (isImageMode()) {
            measureImage(widthMeasureSpec, heightMeasureSpec);
        } else {
            measureText(widthMeasureSpec, heightMeasureSpec);
        }
    }

    @Override
    protected void onSizeChanged(int w, int h, int oldw, int oldh) {
        super.onSizeChanged(w, h, oldw, oldh);
        if (w > 0 && h > 0) {
            int contentWidth = w - (getPaddingLeft() + getPaddingRight());
            int contentHeight = h - (getPaddingTop() + getPaddingBottom());
            configureBounds();
            if (!this.hasCustomTextSize) {
                setTextSize(Math.min(contentWidth, contentHeight));
            }
            updateTextBaselineOffset();
        }
    }

    private void setTextSize(float size) {
        this.textPaint.setTextSize(size);
    }

    private void updateTextBaselineOffset() {
        int height = (getHeight() - getPaddingTop()) - getPaddingBottom();
        Paint.FontMetrics fontMetrics = this.textPaint.getFontMetrics();
        this.textBaselineOffset = (int) (((height - (fontMetrics.bottom - fontMetrics.top)) / 2.0f) + fontMetrics.bottom + 0.5f);
    }

    private static Matrix.ScaleToFit scaleTypeToScaleToFit(ImageView.ScaleType scaleType) {
        return SCALE_TO_FIT_ARRAY[scaleType.ordinal() - 1];
    }

    private void measureImage(int widthMeasureSpec, int heightMeasureSpec) {
        int width;
        int height = 0;
        if (this.drawable == null) {
            this.drawableWidth = -1;
            this.drawableHeight = -1;
            width = 0;
        } else {
            int dWidth = this.drawableWidth;
            height = this.drawableHeight;
            if (dWidth <= 0) {
                dWidth = 1;
            }
            if (height <= 0) {
                height = 1;
                width = dWidth;
            } else {
                width = dWidth;
            }
        }
        setMeasuredDimension(resolveSize(Math.max(width + getPaddingLeft() + getPaddingRight(), getSuggestedMinimumWidth()), widthMeasureSpec), resolveSize(Math.max(height + getPaddingTop() + getPaddingBottom(), getSuggestedMinimumHeight()), heightMeasureSpec));
    }

    private void configureBounds() {
        float scale;
        float dx;
        float dy = 0.0f;
        if (this.drawable != null) {
            int dWidth = this.drawableWidth;
            int dHeight = this.drawableHeight;
            int paddingTop = getPaddingTop();
            int vWidth = (getWidth() - getPaddingLeft()) - getPaddingRight();
            int vHeight = (getHeight() - paddingTop) - getPaddingBottom();
            boolean fits = (dWidth < 0 || vWidth == dWidth) && (dHeight < 0 || vHeight == dHeight);
            if (dWidth <= 0 || dHeight <= 0 || ImageView.ScaleType.FIT_XY == this.scaleType) {
                this.drawable.setBounds(0, 0, vWidth, vHeight);
                this.drawMatrix = null;
                return;
            }
            this.drawable.setBounds(0, 0, dWidth, dHeight);
            if (ImageView.ScaleType.MATRIX == this.scaleType) {
                if (this.matrix.isIdentity()) {
                    this.drawMatrix = null;
                } else {
                    this.drawMatrix = this.matrix;
                }
            } else if (fits) {
                this.drawMatrix = null;
            } else if (ImageView.ScaleType.CENTER == this.scaleType) {
                this.drawMatrix = this.matrix;
                this.drawMatrix.setTranslate((int) (((vWidth - dWidth) * 0.5f) + 0.5f), (int) (((vHeight - dHeight) * 0.5f) + 0.5f));
            } else if (ImageView.ScaleType.CENTER_CROP == this.scaleType) {
                this.drawMatrix = this.matrix;
                if (dWidth * vHeight > vWidth * dHeight) {
                    scale = vHeight / (float) dHeight;
                    dx = (vWidth - (dWidth * scale)) * 0.5f;
                } else {
                    scale = vWidth / (float) dWidth;
                    dx = 0.0f;
                    dy = (vHeight - (dHeight * scale)) * 0.5f;
                }
                this.drawMatrix.setScale(scale, scale);
                this.drawMatrix.postTranslate((int) (dx + 0.5f), (int) (dy + 0.5f));
            } else if (ImageView.ScaleType.CENTER_INSIDE == this.scaleType) {
                this.drawMatrix = this.matrix;
                if (dWidth <= vWidth && dHeight <= vHeight) {
                    scale = 1.0f;
                } else {
                    scale = Math.min(vWidth / (float) dWidth, vHeight / (float) dHeight);
                }
                this.drawMatrix.setScale(scale, scale);
                this.drawMatrix.postTranslate((int) (((vWidth - (dWidth * scale)) * 0.5f) + 0.5f), (int) (((vHeight - (dHeight * scale)) * 0.5f) + 0.5f));
            } else {
                this.tempSrcRect.set(0.0f, 0.0f, dWidth, dHeight);
                this.tempDstRect.set(0.0f, 0.0f, vWidth, vHeight);
                this.drawMatrix = this.matrix;
                this.drawMatrix.setRectToRect(this.tempSrcRect, this.tempDstRect, scaleTypeToScaleToFit(this.scaleType));
            }
        }
    }

    private void measureText(int widthMeasureSpec, int heightMeasureSpec) {
        int height;
        int widthMode = View.MeasureSpec.getMode(widthMeasureSpec);
        int heightMode = View.MeasureSpec.getMode(heightMeasureSpec);
        int widthSize = View.MeasureSpec.getSize(widthMeasureSpec);
        int heightSize = View.MeasureSpec.getSize(heightMeasureSpec);
        int paddingLeft = getPaddingLeft();
        int paddingRight = getPaddingRight();
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        if (widthMode != View.MeasureSpec.EXACTLY) {
            int measuredWidth = Math.max((this.textPaint != null ? (int) (this.textPaint.measureText(this.selectedText) + 0.5f) : 0) + paddingRight + paddingLeft, getSuggestedMinimumWidth());
            widthSize = widthMode == View.MeasureSpec.AT_MOST ? Math.min(widthSize, measuredWidth) : measuredWidth;
        }
        if (heightMode == View.MeasureSpec.EXACTLY) {
            height = heightSize;
        } else {
            height = Math.max(paddingTop + paddingBottom + (this.textPaint != null ? (int) (this.textPaint.getTextSize() + 0.5f) : 0), getSuggestedMinimumHeight());
            if (heightMode == View.MeasureSpec.AT_MOST) {
                height = Math.min(height, heightSize);
            }
        }
        setMeasuredDimension(widthSize, height);
    }

    @Override
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        if (isImageMode()) {
            if (this.drawable != null && this.drawable.isStateful()) {
                this.drawable.setState(getDrawableState());
                invalidate();
            }
            if (this.checkable && this.checked && this.checkedDrawable != null && this.checkedDrawable.isStateful()) {
                this.checkedDrawable.setState(getDrawableState());
                invalidate();
                return;
            }
            return;
        }
        if (this.textColorStateList != null && this.textColorStateList.isStateful()) {
            invalidate();
        }
        if (this.checkable && this.checked && this.checkedTextColorStateList != null && this.checkedTextColorStateList.isStateful()) {
            invalidate();
        }
    }

    public void setChecked(boolean checked) {
        setChecked(checked, false);
    }

    private void setChecked(boolean checked, boolean fromUser) {
        if (this.checked != checked) {
            this.checked = checked;
            invalidate();
            if (this.onCheckedChangeListener != null) {
                this.onCheckedChangeListener.onCheckedChanged(this, this.checked, fromUser);
            }
        }
    }

    @Override
    public void startAnimation(Animation animation) {
        if (DisplayUtils.getDpi() > 160) {
            super.startAnimation(animation);
        }
    }

    @Override
    public void clearAnimation() {
        if (DisplayUtils.getDpi() > 160) {
            super.clearAnimation();
        }
    }

    @Override
    public void setAnimation(Animation animation) {
        if (DisplayUtils.getDpi() > 160) {
            super.setAnimation(animation);
        }
    }

    public void setOnCheckedChangeListener(OnCheckedChangeListener listener) {
        this.onCheckedChangeListener = listener;
    }
}
