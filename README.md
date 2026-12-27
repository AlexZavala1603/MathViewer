# MathViewer

Based on the jqMath project and making use of **JavaScript** technology in conjunction with Kotlin commands; MathViewer is a mathematical formula renderer that can be used in all kinds of Android projects that need to display complex formulas from algebra, physics, chemistry, etc.

As the author mentions, the jqMath project is light, fast and concise. It is standards-based and cross-browser, using MathML when available, plain HTML and CSS otherwise, and avoiding pixmap images.

The project is developed by Jesus Alejandro Granados Zavala and supported by FunDevs.


# Download

At the moment, the way to implement the library is through the aar file, available in the project releases.

# How do I use MathViewer?

1. To use the MathViewer library, make sure there is a link to it in the **build.gradle** file:
```
implementation files ("libs/MathViewer_2.0.0.aar")
```

2. Once you've done the previous step, you can create a MathViewer from the **XML** view of your activity or fragment.
```
<com.fundevs.mathviewer.MathViewer
        android:id="@+id/math_viewer"
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:layout_gravity="center" />
```

3. Then set the formula, text size and color from your activity or fragment. You can call these methods at any time and the view updates itself:
```
val mathViewer: MathViewer = findViewById(R.id.math_viewer)
val formula: String = "\$\$e=mc^2\$\$"

mathViewer.setTextColor("#000000")
mathViewer.setFormula(formula)
mathViewer.setTextSize(22)
```

The surrounding `$$` are optional.

In **Jetpack Compose**, wrap it with `AndroidView`:
```
AndroidView(
    factory = { MathViewer(it) },
    update = { it.setFormula(formula) }
)
```

# Formula syntax

MathViewer uses the jqMath syntax, which is **not LaTeX**: commands such as `\frac` or `\sqrt` are not supported.

| Formula | jqMath |
|---|---|
| Fraction | `{a+b}/c` |
| Square root | `√{x}` |
| Superscript / subscript | `x^2`, `x_1` |
| Sum with limits | `∑↙{i=1}↖n i^2` |
| Text | `\text"speed"=d/t` |

# Demo

The `app` module is a small Compose demo where you can type formulas and change their size and color.
