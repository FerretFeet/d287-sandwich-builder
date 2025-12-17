C.  Customize the HTML user interface for your customer’s application. The user interface should include the shop name, the product names, and the names of the parts.

Note: Do not remove any elements that were included in the screen. You may add any additional elements you would like or any images, colors, and styles, although it is not required.


-- changed file /src/main/resources/templates/mainscreen.html
-- edited text on line 14, 19, 21, 53



D.  Add an “About” page to the application to describe your chosen customer’s company to web viewers and include navigation to and from the “About” page and the main screen.


--edited /src/main/resources/templates/mainscreen.html lines 31,32,68 to match shop theme

-- created file /src/main/resources/templates/aboutpage.html
-- wrote info blurb and added navigation to main page on line#9
--created file /src/main/java/.../controllers/AboutPageController to handle page requests
-- changed file /src/main/resources/templates/mainscreen.html
-- added navigation to about page on line #20
--edited /src/main/java/.../controllers/MainScreenController to handle navigation request line #57-60



E.  Add a sample inventory appropriate for your chosen store to the application. You should have five parts and five products in your sample inventory and should not overwrite existing data in the database.

Note: Make sure the sample inventory is added only when both the part and product lists are empty. When adding the sample inventory appropriate for the store, the inventory is stored in a set so duplicate items cannot be added to your products. When duplicate items are added, make a “multi-pack” part.


--edited /src/main/resources/templates/mainscreen.html line 32 again to make sense thematically
--edited /src/main/java/.../bootstrap/BootStrapData lines 42-118 to add list of parts and products



F.  Add a “Buy Now” button to your product list. Your “Buy Now” button must meet each of the following parameters:
•  The “Buy Now” button must be next to the buttons that update and delete products.
•  The button should decrement the inventory of that product by one. It should not affect the inventory of any of the associated parts.
•  Display a message that indicates the success or failure of a purchase.

--edited /src/main/resources/templates/mainscreen.html line86 to add Buy Now button
--created Success.html and Failure.html to display message after Buy Now button pressed.  include nav to mainscreen
--edited /src/main/java/.../controllers/AddProductController lines 176-191 to add control for Buy Now button 

****After first submission, edited /src/main/java/.../controllers/AddProductController line 182 to fix error when buying product with 1 inventory.



G.  Modify the parts to track maximum and minimum inventory by doing the following:
•  Add additional fields to the part entity for maximum and minimum inventory.
•  Modify the sample inventory to include the maximum and minimum fields.
•  Add to the InhousePartForm and OutsourcedPartForm forms additional text inputs for the inventory so the user can set the maximum and minimum values.
•  Rename the file the persistent storage is saved to.
•  Modify the code to enforce that the inventory is between or at the minimum and maximum value.


--edited /src/main/java/.../domain/Part line 33-34 include min/max inventory fields && lines 86-93 getters and setters
--edited /src/main/java/.../bootstrap/BootStrapData lines 49-50, 60-61, 72-73, 83-84, 95-96 to include min/max fields in parts inventory.  Also deleted part 6 b/c unneeded.
--edited src/main/resources/templates/InhousePartForm lines 20-24 to add inputs for min/max inventory in form
--edited src/main/resources/templates/OutsourcedPartForm.html lines 21-26 to add inputs for min/max inventory in form
--edited src/main/resources/application.properties line 6 to change db storage
--created src/main/java/com/example/demo/validators/InventoryValidator.java and src/main/java/com/example/demo/validators/ValidInventory.java to enforce inventory between min/max
--edited src/main/java/com/example/demo/domain/Part.java line 19 to add annotation to enforce InventoryValidator


H.  Add validation for between or at the maximum and minimum fields. The validation must include the following:
•  Display error messages for low inventory when adding and updating parts if the inventory is less than the minimum number of parts.
•  Display error messages for low inventory when adding and updating products lowers the part inventory below the minimum.
•  Display error messages when adding and updating parts if the inventory is greater than the maximum.

--created src/main/resources/templates/InvalidMinInv.html as error message for inventory less than minimum,
    src/main/resources/templates/InvalidMaxInv.html for inventory more than maximum, and edited file
    src/main/java/com/example/demo/controllers/AddInhousePartController.java lines 43-44 and file
    src/main/java/com/example/demo/controllers/AddOutsourcedPartController.java lines 44-45 to redirect to error message pages


I.  Add at least two unit tests for the maximum and minimum fields to the PartTest class in the test package.

--edited src/test/java/.../domain/PartTest.java lines 85-120 to add tests for the getters and setters of the min/max fields


J.  Remove the class files for any unused validators in order to clean your code.
--all validators used, no edit required





<strong>** DO NOT DISTRIBUTE OR PUBLICLY POST SOLUTIONS TO THESE LABS. MAKE ALL FORKS OF THIS REPOSITORY WITH SOLUTION CODE PRIVATE. PLEASE REFER TO THE STUDENT CODE OF CONDUCT AND ETHICAL EXPECTATIONS FOR COLLEGE OF INFORMATION TECHNOLOGY STUDENTS FOR SPECIFICS. ** </strong>

# WESTERN GOVERNORS UNIVERSITY
## D287 – JAVA FRAMEWORKS
Welcome to Java Frameworks! This is an opportunity for students to implement user interfaces and learn to leverage existing frameworks, assets, and content for object-oriented programming.
FOR SPECIFIC TASK INSTRUCTIONS AND REQUIREMENTS FOR THIS ASSESSMENT, PLEASE REFER TO THE COURSE PAGE.
## BASIC INSTRUCTIONS
For this project, you will use the Integrated Development Environment (IDE) link in the web links section of this assessment to install the IDE, IntelliJ IDEA (Ultimate Edition). All relevant links are on the course page. Please refer to the course of study for specific links. You will sign up for a free student license using your WGU.edu email address. Please see the “IntelliJ Ultimate Edition Instructions” attachment for instructions on how do this. Next you will download the “Inventory Management Application Template Code” provided in the web links section and open it in IntelliJ IDEA (Ultimate Edition). You will upload this project to a private external GitLab repository and backup regularly. As a part of this, you have been provided with a base code (starting point).

## SUPPLEMENTAL RESOURCES
1.	How to clone a project to IntelliJ using Git?

> Ensure that you have Git installed on your system and that IntelliJ is installed using [Toolbox](https://www.jetbrains.com/toolbox-app/). Make sure that you are using version 2022.3.2. Once this has been confirmed, click the clone button and use the 'IntelliJ IDEA (HTTPS)' button. This will open IntelliJ with a prompt to clone the proejct. Save it in a safe location for the directory and press clone. IntelliJ will prompt you for your credentials. Enter in your WGU Credentials and the project will be cloned onto your local machine.

2. How to create a branch and start Development?

- GitLab method
> Press the '+' button located near your branch name. In the dropdown list, press the 'New branch' button. This will allow you to create a name for your branch. Once the branch has been named, you can select 'Create Branch' to push the branch to your repository.

- IntelliJ method
> In IntelliJ, Go to the 'Git' button on the top toolbar. Select the new branch option and create a name for the branch. Make sure checkout branch is selected and press create. You can now add a commit message and push the new branch to the local repo.

## SUPPORT
If you need additional support, please navigate to the course page and reach out to your course instructor.
## FUTURE USE
Take this opportunity to create or add to a simple resume portfolio to highlight and showcase your work for future use in career search, experience, and education!

