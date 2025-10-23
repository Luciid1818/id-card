<!DOCTYPE html>
<html>

<head>
    <title>Registration Form</title>
    <style>
        body {
            background: #222;
            color: #ededed;
            font-family: Arial, sans-serif;
            display: flex;
            justify-content: center;
            align-items: center;
            min-height: 100vh;
            margin: 0;
        }

        .form-container {
            background: #333;
            padding: 2rem 2.5rem;
            border-radius: 10px;
            box-shadow: 0 2px 10px rgba(0, 0, 0, 0.2);
            width: 350px;
        }

        h2 {
            color: #4FC3F7;
            text-align: center;
            margin-bottom: 1.5rem;
        }

        label {
            display: block;
            margin-bottom: .5rem;
        }

        input {
            width: 100%;
            padding: .5rem;
            margin-bottom: 1.2rem;
            border: none;
            border-radius: 4px;
            font-size: 1rem;
        }

        button {
            width: 100%;
            padding: .7rem;
            background: #4FC3F7;
            color: #222;
            font-size: 1rem;
            border: none;
            border-radius: 6px;
            cursor: pointer;
            margin-top: .5rem;
        }

        button:hover {
            background: #0288d1;
            color: #fff;
        }
    </style>
</head>

<body>
    <div class="form-container">
        <h2>Register</h2>
        <form action="register" method="post">
            <label for="username">Username:</label>
            <input type="text" id="username" name="username" required>

            <label for="email">Email:</label>
            <input type="email" id="email" name="email" required>

            <label for="password">Password:</label>
            <input type="password" id="password" name="password" required minlength="6">

            <button type="submit">Sign Up</button>
        </form>
    </div>
</body>

</html>